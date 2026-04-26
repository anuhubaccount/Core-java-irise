package com.java.core.scanner;
import java.util.Scanner;
public class UserDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter First name: ");
		String fname =sc.nextLine();
		System.out.println("Enter last name");
		String lname =sc.nextLine();
		System.out.println("Enter year of birth ");
		 int yob = sc.nextInt();
		
		
		System.out.println("\n ---user Details---");
		System.out.println("First name: "+fname);
		System.out.println("Last name: "+lname);
		System.out.println("year of birth "+yob);
		sc.close();
		
		
		

	}

}
