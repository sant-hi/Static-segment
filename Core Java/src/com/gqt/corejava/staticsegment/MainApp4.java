package com.gqt.corejava.staticsegment;
import java.util.Scanner;
class AadhaarCard{
	String name;
	String aadhaarNumber;
    String dateOfBirth;
    String gender;
    String address;
    static String nationality;
    
    static {
    	nationality="Indian";
    }
    void collectData () {
    	Scanner sc=new Scanner(System.in);
        System.out.println("Aadhaar Card Details:");
        System.out.println("Name           : ");
        name=sc.nextLine();
        System.out.println("Aadhaar Number : ");
        aadhaarNumber=sc.nextLine();
        System.out.println("Date of Birth  : ");
        dateOfBirth=sc.nextLine();
        System.out.println("Gender         : ");
        gender=sc.nextLine();
        System.out.println("Address        : ");
        address=sc.nextLine();
          
    }
    void display() {
		System.out.println("----- Aadhar Card Details -----");
		System.out.println("Name          : " + name);
		System.out.println("Aadhar Number : " + aadhaarNumber);
		System.out.println("DOB           : " + dateOfBirth);
		System.out.println("Gender        : " + gender);
		System.out.println("Address       : " + address);
		System.out.println("Nationality   : " + nationality);
	}
}
public class MainApp4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AadhaarCard a1=new AadhaarCard();
		AadhaarCard a2=new AadhaarCard();
		System.out.println("Person 1:");
		a1.collectData();
		a1.display();
		System.out.println("------------------------------");

		System.out.println("Person 2:");
		a2.collectData();
		a2.display();
		System.out.println("------------------------------");
	}

}
