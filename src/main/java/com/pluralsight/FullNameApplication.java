package com.pluralsight;

import java.util.Scanner; // Imports the Scanner class from Java's utility library to read user input

public class FullNameApplication { // Declares class. First letter of each word should be capital
    public static void main(String[] args) {


        Scanner keyboard = new Scanner(System.in);
        /* first we pass in our Scanner object to take user input
        - Creates a Scanner object and names it keyboard
        - new Scanner(System.in) sets up the object to read from the keyboard
        - System.in represents the standard input stream, which is the actual keyboard we're typing from
        */

        System.out.print("First Name: "); //print, NOT println, displays the String and waits on the same line for input
        String firstName = keyboard.nextLine().trim();
        /* hits a 'pause' button in the program, waits for user to type and hit ENTER
        - Captures everything user typed
        - Stores it in a new String variable called 'firstName'
        */

        System.out.print("Middle Name - Hit 'ENTER' to skip: ");
        String middleName = keyboard.nextLine().trim();
        /*
        Waits for user input, but becomes empty String if user hits ENTER without typing anything
        Note: An empty string has zero characters. but is still a valid String object
        */

        System.out.print("Last Name: ");
        String lastName = keyboard.nextLine().trim();

        System.out.print("Suffix: ");
        String suffix = keyboard.nextLine().trim();

        String fullName = firstName + " " + lastName;
        /* Creates a new String variable called fullName
        - Uses string concatenation to join strings together
        - The starting point with minimum requirements, first and last name
        */

        if ((middleName.isEmpty())) {
            /* using an if-else to check if middle name was entered.
            -'if' has an empty body because if middle name is empty, it does nothing.
            - .isEmpty() is a method that belongs to every String object in Java.
            - Functions: Checks if a string contains zero characters.
                         Returns a boolean value of true or false*/

        } else {
            fullName = firstName + " " + middleName + " " + lastName;
        }

        if (suffix.isEmpty()) {

        } else {
            fullName = fullName + "," + suffix;

        }
        System.out.println("Full name: " + fullName);
    }
}