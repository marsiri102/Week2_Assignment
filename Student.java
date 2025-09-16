package com.mycompany.csc229_211review_lab02hw;



public class Student extends Person {

    private double gpa;
    private String address;

    //This will print the student info
    public String toString(){
        return "(Student name: " + getName() + ", Student age: " + getAge() + ", Student address: " + address + ", Student gpa: " + gpa + ")";
    }
    //this will call person constructor to set name and age
    public Student(String name, short age) {
        super(name, age);
    }
    //getters and setters
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
}



	// ToDo 1: Make this class a child of Person
	
	// ToDo 2: Fix the resulting errors
	
	// ToDo 3: Add a field for GPA and create setter and getter
	
	// ToDo 4: Add comments to your code

