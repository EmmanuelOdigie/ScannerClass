import java.util.Scanner; // import scanner library

public class MyClass { // class made
  public static void main(String args[]) { // reads,runs & executes code
  Scanner myObj = new Scanner(System.in); // created a object of the scanner class, System.in allow for keyboard use
  System.out.println("Enter Username:"); // display text
  
  String userName = myObj.nextLine(); // created a string type variable userName and got the object I created to call onto the 'nextLine()' function to read user's input
  System.out.println("Username is: " + userName); // display text from string userName
  
  System.out.println(); // creates linebreak
  
  System.out.println("Enter your age: ");// display text
  int age = myObj.nextInt();//reads in the input and assigns it to the variable
  myObj.nextLine();//this clears the line, for other inputs to be put in later on, due to te fact with integers that doesnt happen
  System.out.println("Your age is: " + age); // display text
  
  System.out.println();// creates linebreak
  
  System.out.println("Enter Address: "); // display text
  String address = myObj.nextLine(); // reads in string 'text' through the object created and assignd it to variable string address
  System.out.println("Address is: " + address); // display text
  
  System.out.println(); // creates linebreak
  
  System.out.println("Please enter your favourite number, colour & best friends name: "); // display text
  
 // numerical input
  int favNumber = myObj.nextInt(); // object creatd calls onto nextInt to read in integers and assign it to variale integer favNumber
  myObj.nextLine(); // prevents error going from reading in the values from int to string
  
 // String inputs
  String colour = myObj.nextLine(); // object calls onto nextLine to read in the string input
  String bffName = myObj.nextLine(); // // object calls onto nextLine to read in the string input
  
  
  // display text from the variables/attributes created
  System.out.println("Favourite Number: " + favNumber);
  System.out.println("Favourite Colour: " + colour);
  System.out.println("Favourite Friend: " + bffName);
  
  }
}