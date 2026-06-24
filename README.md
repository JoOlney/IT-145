# IT-145
Found in App Development: SNHU 2025

Module Summaries:

Module 1 — Pet BAG System Design (Pseudocode & Flowchart)

Before writing any Java code, the Pet BAG check-in process was designed using pseudocode and a two-part flowchart.

Check-in logic:
Accept a dog or cat at intake
Verify space is available (max 30 dog spaces, 12 cat spaces); deny if full
Determine if the pet is new or returning; collect new info or update existing info
For dogs: if the stay is 2 or more days, offer grooming and add the fee if accepted
Decrement the appropriate space counter and confirm check-in
Flowchart coverage:
flow_chart1.docx — entry point through the new/returning branch for both dogs and cats
flowchart2.docx — grooming decision, space assignment, and check-in confirmation

Project 1 — Pet BAG (pet.java)

A Java class that models a pet in the Pet BAG boarding system.
Class: Pet (package PetBAG)
Key methods:

setPetType() — prompts user for "cat" or "dog", case-insensitive; re-prompts on invalid input
setPetAge() — validates age is an integer between 0 and 99; loops and re-prompts on invalid input
setDogSpaces(int) / setCatSpaces() — validates non-negative space counts
growPet(int, int) — increases dog and/or cat space capacity
addPetToSpaces() — decrements the appropriate space counter when a pet is checked in
setAmountDue(double) — validates amount is ≥ 0.0
Constructors:

Full constructor accepting all seven attributes
Default constructor initializing to empty strings, −1 for space/day counts, and 0.0 for amount
OOP principles applied:

Encapsulation — all attributes are private; access is controlled exclusively through public getters and setters
Input validation is embedded in setters, keeping the calling code clean and preventing invalid state
Module 7 — Paint Calculator (Paint1.java and Paint2.java)
Two iterations of a paint calculator that compute how much paint is needed to cover a wall.

Paint1 — Input Validation with try/catch

Prompts the user for wall height and width (in feet), validates both inputs using a while loop with try/catch for InputMismatchException, then calculates:
Wall area = height × width
Gallons needed = area ÷ 350 sq ft per gallon
Validation behavior: Negative or zero values trigger an error message and re-prompt; non-numeric input is caught by the exception handler and the invalid token is cleared from the scanner.

Paint2 — Adds Can Count with Math.ceil()
Extends Paint1 with an additional output: the number of paint cans needed, rounded up to the nearest whole can using Math.ceil().
cansNeeded = Math.ceil(gallonsPaintNeeded / gallonsPerCan);
System.out.println("Cans needed: " + cansNeeded + " can(s)");

Key concepts practiced: try/catch, InputMismatchException, while loops for input validation, java.lang.Math, Scanner

Project 2 — Grazioso Salvare Rescue Animal System
A console-based animal management application for Grazioso Salvare, a fictional rescue animal training organization. The system tracks dogs and monkeys through intake, training, reservation, and in-service deployment.

Class Hierarchy

RescueAnimal          (base class)
├── Dog               (extends RescueAnimal — adds breed)
└── Monkey            (extends RescueAnimal — adds species, tail length, height, body length)

RescueAnimal.java — Base Class
Defines the shared data model for all rescue animals.
Attributes: name, animalType, gender, age, weight, acquisitionDate, acquisitionCountry, trainingStatus, reserved (boolean), inServiceCountry
All attributes are private with full public getter/setter pairs. The class uses a no-argument constructor, with all field values set through setter methods.

Dog.java — Dog Subclass
Extends RescueAnimal and adds a single breed-specific attribute: breed.
The constructor accepts all RescueAnimal fields plus breed, calling the inherited setX() methods from the parent class via super-compatible setter calls. Includes getBreed() and setBreed() accessors.

Monkey.java — Monkey Subclass
Extends RescueAnimal and adds four primate-specific attributes: species, tailLength, height, and bodyLength.
The constructor accepts all RescueAnimal fields plus the four primate attributes. Includes full getter/setter pairs for each monkey-specific field.
Allowed species (6): Capuchin, Guenon, Macaque, Marmoset, Squirrel Monkey, Tamarin

Driver.java — Main Application
The entry point and controller for the entire system. Manages ArrayList<Dog>, ArrayList<Monkey>, and a speciesList of the six allowed monkey species.

Key methods:
intakeNewDog(Scanner) — collects all dog attributes; checks for duplicate name before adding to dogList
intakeNewMonkey(Scanner) — validates species against the allowed speciesList, checks for duplicate name, then collects all monkey attributes and adds to monkeyList
reserveAnimal(Scanner) — prompts for animal type and name, locates the animal in the appropriate list, displays current reservation status, and allows the operator to toggle it
printAnimals(String) — accepts "dog", "monkey", or "available" and prints the corresponding filtered list

Reflection:
Project 2 made the value of inheritance immediately practical. RescueAnimal defines the ten attributes every animal shares — name, gender, age, training status, and so on — once. Dog and Monkey each add only the fields specific to their type. Without inheritance, every attribute and its getter/setter would have to be duplicated in both classes. With it, a change to how trainingStatus works propagates automatically to both subclasses without touching either of them.

Encapsulation was just as important. Making every attribute private and controlling all access through public setters means that validation logic lives in one place. When intakeNewMonkey checks speciesList.contains(species) before ever creating a Monkey object, it guarantees that no Monkey in the system has an invalid species — because the only path to creating one runs through that check.

The Driver class handles too many responsibilities — input collection, validation, list management, and display logic are all mixed together in a single file. A cleaner design would separate the data (the lists and their management) from the user interface (the menu and input prompts). This separation would make the system much easier to extend — adding a new animal type, for instance, would require changes in far fewer places.
