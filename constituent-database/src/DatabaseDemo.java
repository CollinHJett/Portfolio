import java.util.Scanner;
import java.util.HashMap;
import java.util.UUID;
//An edit of my original program - this version separates each function into individual methods
//Names, counties and affiliations are encrypted before they are stored, and decrypted when they are shown

public class DatabaseDemo {
    //The reason why I have this here is to initialize all the variables we need - I put them here so
    //That they are initialized throughout all the program, including the various methods
    private static final Scanner keyboard = new Scanner(System.in);
    private static final ReverseCipher cipher = new ReverseCipher();
    private static final HashMap<UUID, Constituent> database = new HashMap<>();
    private static int option;
    private static final int VIEW_DATABASE = 1;
    private static final int ADD_CONSTITUENT = 2;
    private static final int SEARCH_CONSTITUENT = 3;
    private static final int EDIT_CONSTITUENT = 4;
    private static final int CLOSE_DATABASE = 5;


    public static void main(String[] args) {
        //A made-up record, so there is something to look at right away
        storeConstituent("Jane Doe", 38, "Cuyahoga", "Independent");
        boolean working = true;
        while (working) {
            displayMenu();
            switch (option) {


                case VIEW_DATABASE: {
                    viewDatabase();
                    break;
                }
                case ADD_CONSTITUENT: {
                    addConstituent();
                    break;
                }
                case SEARCH_CONSTITUENT: {
                    searchConstituent();
                    break;
                }
                case EDIT_CONSTITUENT: {
                    editConstituent();
                    break;
                }
                case CLOSE_DATABASE: {
                    System.out.println("Closing database...");
                    working = false;
                    break;
                }
                default: {
                    System.out.println("Invalid option! Please only select integers 1-5.");
                }
            }
        }
    }


    //This method allows the user to view the current entries in the database.
    public static void viewDatabase() {
        for (UUID id : database.keySet()) {
            printConstituent(id);
        }
    }


    //This method fires at the beginning of the while loop - showing the menu options.
    private static void displayMenu() {
        do {
            System.out.println("\nConstituent Database Options:");
            System.out.println("1: View Database - Display all records");
            System.out.println("2: Add Constituent - Enter details for a new record");
            System.out.println("3: Search Constituent - Find a record by ID");
            System.out.println("4: Edit Constituent - Modify an existing record");
            System.out.println("5: Close Database - Exit the program");
            System.out.print("Please select an option (1-5): ");
            try {
                option = Integer.parseInt(readLine());
                break;  // Exit the loop if input is successful
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number between 1 and 5.");
            }
        } while (true);
    }


    //This allows the user to add a constituent should they wish to
    private static void addConstituent() {
        System.out.println("Please enter the name of the new Constituent: ");
        String newName = readLine();
        int newAge = promptAge("Please enter the age of the new Constituent: ");
        System.out.println("Please enter the county of the new Constituent: ");
        String newCounty = readLine();
        System.out.println("Please enter the party affiliation of the new Constituent: ");
        String newAffiliation = readLine();

        UUID newId = storeConstituent(newName, newAge, newCounty, newAffiliation);
        System.out.println("Added constituent to the database. Their ID is " + newId);
    }


    //This allows the user to search a constituent should they wish to
    private static void searchConstituent() {
        UUID keySearch = promptId();
        if (keySearch != null) {
            printConstituent(keySearch);
        }
    }


    //This method allows the user to edit a constituent should they wish to
    private static void editConstituent() {
        UUID keySearch = promptId();
        if (keySearch == null) {
            return;
        }

        Constituent constituent = database.get(keySearch);
        System.out.println("\nWhat would you like to edit?");
        System.out.println("1 - Name");
        System.out.println("2 - Age");
        System.out.println("3 - County");
        System.out.println("4 - Party Affiliation");
        switch (readLine()) {
            case "1": {
                System.out.println("Enter new name: ");
                constituent.setName(cipher.encryptData(readLine()));
                System.out.println("Name updated!");
                break;
            }
            case "2": {
                constituent.setAge(promptAge("Enter new age: "));
                System.out.println("Age updated!");
                break;
            }
            case "3": {
                System.out.println("Enter new county: ");
                constituent.setCounty(cipher.encryptData(readLine()));
                System.out.println("County updated!");
                break;
            }
            case "4": {
                System.out.println("Enter new party affiliation: ");
                constituent.setAffiliation(cipher.encryptData(readLine()));
                System.out.println("Party affiliation updated!");
                break;
            }
            default:
                System.out.println("Invalid option! Please try again");
        }
    }


    //This encrypts a new record, adds it to the database and returns the unique ID it was given
    private static UUID storeConstituent(String name, int age, String county, String affiliation) {
        UUID newId = UUID.randomUUID();
        database.put(newId, new Constituent(
                cipher.encryptData(name),
                age,
                cipher.encryptData(county),
                cipher.encryptData(affiliation)));
        return newId;
    }


    //This shows one record along with its ID, decrypting it first so that it's readable
    private static void printConstituent(UUID id) {
        Constituent stored = database.get(id);
        Constituent readable = new Constituent(
                cipher.decryptData(stored.getName()),
                stored.getAge(),
                cipher.decryptData(stored.getCounty()),
                cipher.decryptData(stored.getAffiliation()));
        System.out.println("\nID: " + id);
        System.out.println(readable);
    }


    //This asks for an ID and returns it if it's in the database - otherwise it says what's wrong and returns null
    private static UUID promptId() {
        System.out.println("Enter constituent ID (View Database shows them): ");
        try {
            UUID id = UUID.fromString(readLine());
            if (database.containsKey(id)) {
                return id;
            }
            System.out.println("Constituent not found in the database.");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid UUID entered.");
        }
        return null;
    }


    //This keeps asking for an age until it gets one that makes sense
    private static int promptAge(String prompt) {
        while (true) {
            System.out.println(prompt);
            try {
                int age = Integer.parseInt(readLine()); // Attempts to convert the input into an integer
                if (age >= 0) {
                    return age;
                }
                System.out.println("Invalid age. Age can't be negative.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid age. Please enter a valid number."); // Handles non-integer inputs
            }
        }
    }


    //Every answer is read as a whole line, so nothing is left over to trip up the next question
    private static String readLine() {
        if (!keyboard.hasNextLine()) {
            //The input has ended (Ctrl+D / Ctrl+Z), so there is nothing left to ask
            System.out.println("\nClosing database...");
            System.exit(0);
        }
        return keyboard.nextLine().trim();
    }
}
