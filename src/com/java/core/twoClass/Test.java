package com.java.core.twoClass;

public class Test {
	public static void main(String []args) {
	
	//Requirement ->fname =John, iname =wick , yob =1999
	//username ->Johnwick
	UsernameGenerator generator = new UsernameGenerator();
	String username = generator.getUsername("John","Wick",1999);
	
	System.out.println("Username is: " + username);
	}

}
