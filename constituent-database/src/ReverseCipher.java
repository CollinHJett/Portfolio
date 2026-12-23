//this is a simple cipher meant to mimic how an actual cipher might work
//it only reverses the string for simplicity's sake, so it doesn't really protect anything
//the rest of the program only uses encryptData and decryptData, so a real one (like AES) could take its place later
public class ReverseCipher {

    public String encryptData(String data) {
        return new StringBuilder(data).reverse().toString();
    }

    public String decryptData(String encryptedData) {
        return new StringBuilder(encryptedData).reverse().toString();
    }
}
