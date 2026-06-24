/* 
 * JoAnn Olney
 * Project 1- Mod 4
 *IT-145 
 */

package PetBAG; //create package PetBAG
import java.util.Scanner; //import Scanner class


public static class Pet { //class Pet created
	public static Scanner input = new Scanner(System.in); //new scanner created 
	//attributes of class Pet 
	private static String petType;
	private static String petName;
	private static int petAge;
	private static int dogSpaces;
	private static int catSpaces;
	private static int daysStay;
	private static double amountDue;
	
	//constructor for Pet with all parameters
	public static Pet(String petType, String petName, int petAge, int dogSpaces, int catSpaces, int daysStay, double amountDue) {
		this.petType = petType;
		this.petName = petName;
		this.petAge = petAge;
		this.dogSpaces = dogSpaces;
		this.catSpaces = catSpaces;
		this.daysStay = daysStay;
		this.amountDue = amountDue;
	}
	
	//default constructor for the instance variables of class Pet with no parameters
	//-1 and 0.0 used to show that no integers have been set yet
	public static Pet() {
		petType = "";
		petName = "";
		petAge = 0.0;
		dogSpaces = -1;
		catSpaces = -1;
		daysStay = -1;
		amountDue = 0.0;
	}
	
	//getter for petType
	public static String getPetType() {
		return petType;
	}
	
	//setter for petType
	public static void setPetType() {
		System.out.println("Is the animal a cat or dog?: ");
		String petType = input.nextLine();
		
		if (petType.equalsIgnoreCase("cat")) { //ignore the capitalization of cat 
			this.petType = "cat"; //if cat is entered, set petType to cat
			System.out.println("You have selected" + this.petType + "as the type of pet for Pet BAG."); //output for selecting cat as petType
			
		} else if (petType.equalsIgnoresCase("dog")) { //ignore the capitalization of dog
			this.petType = "dog"; //if dog is entered, set petType to dog
			System.out.println("You have selected" + this.petType + "as the type of pet for Pet BAG."); //output for selecting dog as petType
			
		} else {
			System.out.println("You did not select a valid pet! Enter cat or dog."); //not entering a valid petType, returns message to enter valid pet
			setPetType();
		}		
	
	//getter for petName
	public static String getPetName() {
		return petName;
	}
	
	//setter for petName 
	public static void setPetName() {
		System.out.println("Enter the pets name: "); //output to user to enter the pets name
		this.petName = input.nextLine(); //read the pets name from the user
		setPetName = setPetName.replaceALL("" + petName);
		System.out.println("The pets name is set as: " + getPetName()); //output what the pets name is 	
	}
	
	//getter for petAge
	public static int getPetAge() {
		return petAge;
	}
	
	//setter for petAge
	public static void setPetAge() {
		int petAge = input.nextLine();
		//prompt the user to enter a pets age betwenn 0 and 99
		while (petAge < 0 || petAge >99 ) { 
			System.out.println("Enter a pets age between 0 and 99: "); //output of prompt
			
			//make sure the age is valid (0-99)
			if (input.hasNextInt()) {
				petAge = input.nextInt(); //read the users age input 
				if (petAge < 0 || petAge > 99); { //throw an error if a negative or over 99
					System.out.println("The pets age must be between 0 and 99. ERROR!");
				}
	 } else { //throw an error if an int is not entered 
		 System.out.println("ERROR, enter a valid integer 0-99.");
		 input.nextLine();
	}

	//getter for dogSpaces
	public static int getDogSpaces() {
		return dogSpaces;
	}
	
	//setter for dogSpaces
	public static void setDogSpaces(int dogSpaces) {
		if (dogSpaces >= 0) { //spaces for dogs must be 0 or larger
			this.dogSpaces = dogSpaces;
			System.out.println("The number of dog spaces is: " + dogSpaces); //output for the number of dogSpaces
		}	else {
				System.out.println("Dog spaces must be a positive number, ERROR!"); //throw error if negative #, cant have negative dogs
		}
	}
	
	//getter for catSpaces
	public static int getCatSpaces() {
		return catSpaces;
	}
	
	//setter for catSpaces
	public static void setCatSpaces() {
		if (catSpaces >= 0) {  //spaces for cats must be 0 or larger
			this.catSpaces = catSpaces;
			Syatem.out.println("The number of cat spaces is: " + catSpaces); //output for the number of catSpaces
		}	else {
			System.out.println("Cat spaces must be a non-negative number, ERROR!"); //throw error if negative #, cant have negative number of cats
		}
	}

	//method to increase dogSpaces or catSpaces
	public static void growPet(int extraDogSpaces, int extraCatSpaces); {
		setDogSpaces(dogSpaces + extraDogSpaces); // add extra spaces for dogs
		setCatSPaces(catSpaces + extraCatSpaces); // add extra spaces for cats 
	
	//getter for daysStay
	public static int getDaysStay() {
		return daysStay;
	}
	
	//setter for daysStay 
	public static void setDaysStay(int daysStay) {
		if (daysStay >= 0) { // number of days the pet stays must be validated to greater or equal to 0 
			this.daysStay = daysStay;
		}	else {
			System.out.println("The number of days for the stay must be equal of greater to 0."); //cant be a negative number for the days stayed for the pet 		
		}

	//getter for amountDue
	public static synchronized double getAmountDue() {
		return amountDue;
	}
	
	//setter for amountDue
	public static void setAmountDue(double amountDue) {
		if (amountDue >= 0.0) { //amount due must be equal or greater than 0.0, checking that
		}	else {
				System.out.println("Must enter a value of 0 or greater."); //output if a negative number is entered, it will lead to an error
		}
	}
	
	//add the pet to a space 
	public static void addPetToSpaces() {
		//is the pet a cat or dog?
		if (getPetType().equalsIgnoreCase("cat") && catSpaces > 0) {
			catSpaces--; //decreases catSpaces that are open 
			System.out.println(getPetName() + "the cat has been added to a space."); //output for adding a cat to a space
		} else if (getPetType().equalsIgnoreCase("dog") && dogSpaces > 0) {
			dogSpaces--; //decrease dogSpaces that are open
			System.out.println(getPetName() + "the dog has been added to a space."); //output for adding a dog to a space
		}
	}	
	public static void main(String[] args) {
		//create the instance with 30 spaces for dogs and 12 spaces for cats
		Pet pet = new Pet(30, 12);
		//display the initial count for spaces 
		pet.displaySpaces();
	}	
}