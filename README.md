# Portfolio

A collection of my C++, C#, and Java projects, built as part of my computer science portfolio.

| Project | Language | What it does |
| --- | --- | --- |
| [2D side-scroller scripts](2d-scroller-scripts) | C# (Unity) | Player movement, health, death, and an enemy that chases you |
| [Constituent database](constituent-database) | Java | Add, search, and edit records from a menu |
| [Student grades](student-grades) | C++ | Find a class's average, highest, and lowest grades |
| [Calculator](calculator) | C++ | Do basic arithmetic without tripping over bad input |

To run the projects, clone this repository and use the commands below from its top folder. The C++ projects need CMake 3.28 or newer, and the Java project needs JDK 11 or newer.

## 2D side-scroller scripts

Scripts from my 2D side-scroller escapade, written in C# for Unity. The rest of the Unity project isn't here, so they can't be run on their own.

| Script | What it does |
| --- | --- |
| [`PlayerMovement`](2d-scroller-scripts/PlayerMovement.cs) | Runs, jumps, checks for the ground, and sets the matching animations |
| [`Player`](2d-scroller-scripts/Player.cs) | Keeps track of health and handles damage and death |
| [`HealthBar`](2d-scroller-scripts/HealthBar.cs) | Shows health on a slider that changes color as it drops |
| [`AIChase`](2d-scroller-scripts/AIChase.cs) | Makes an enemy follow the player |
| [`InstantDeath`](2d-scroller-scripts/InstantDeath.cs) | Kills the player on contact, for hazards such as spikes |
| [`Item`](2d-scroller-scripts/Item.cs) | Describes an inventory item: its name, ID, damage, and icon |

To use them in a Unity project, put `Player` and `PlayerMovement` on the same object. Its Animator needs three bool parameters: `isGrounded`, `isJumping`, and `isRunning`. An enemy with `AIChase` needs the first two.

## Constituent database

A menu-driven console app that keeps a record of each constituent's name, age, county, and party affiliation. Every record gets a unique ID, which you use to look it up or edit it.

Text is passed through a stand-in cipher before it's stored. The cipher only reverses the text, so it shows where encryption would go but isn't secure. Records are kept in memory and are gone once the program closes.

```bash
javac -d constituent-database/out constituent-database/src/*.java
java -cp constituent-database/out DatabaseDemo
```

```text
Please select an option (1-5): 1

ID: 737f2442-6aad-420c-884d-434729976966
Name: Jane Doe
Age: 38
County: Cuyahoga
Affiliation: Independent
```

## Student grades

Asks for each student's name and grade, then shows the class average and who has the highest and lowest grades. If an answer isn't a valid number, it asks again.

```bash
cmake -S student-grades -B build/student-grades
cmake --build build/student-grades
./build/student-grades/student-grades
```

```text
How many students are in your class? 3
Enter name for student 1: John Smith
Enter grade for student 1: 90
Enter name for student 2: Amy Lee
Enter grade for student 2: 84
Enter name for student 3: Sam Ortiz
Enter grade for student 3: 78
Name: John Smith, Grade: 90
Name: Amy Lee, Grade: 84
Name: Sam Ortiz, Grade: 78
Average grade: 84
Student with highest grade: John Smith
Student with lowest grade: Sam Ortiz
```

## Calculator

Adds, subtracts, multiplies, and divides, then lists all of your results when you exit. If you type something that isn't a number, or try to divide by zero, it asks again.

```bash
cmake -S calculator -B build/calculator
cmake --build build/calculator
./build/calculator/calculator
```

```text
Please select an option (1-5): 4
Enter the first number: 10
Enter the second number: 0
Cannot divide by zero! Please try again.
Enter the second number: 4
10 / 4 = 2.5
```

If you build the C++ projects with Visual Studio, the programs end up one level deeper, for example in `build/calculator/Debug`.
