package com.mycompany.csc229_211review_lab02hw;

import java.util.Scanner;

/**
 *
 * @author MoaathAlrajab
 */
public class DriverClass {
	
	public static void main(String[] args) {
        //created scanner
        Scanner scnr = new Scanner(System.in);

		// ToDo 5: Fix the error
		
		// ToDo 6: Fix the constructor of Student class
		
		// ToDo 7: Add a toString method for Student class
		
		Student std1= new Student("James", (short)20);
		
		// ToDo 8: Set the gpa of the student using the scanner and user
		// 			input and then print the output.

        //get student gpa /user input
        System.out.print("Enter gpa: ");
        //this will read decimal value from the input
        double gpa = scnr.nextDouble();
        std1.setGpa(gpa);

		System.out.println(std1);

        scnr.close();
		
		// ToDo 9: add comments and explain your code
		
		// ToDo 10: submit using a pull request.
	}

}