package com.java.core.twoClass;

public class UsernameGenerator {
	
	//yob =1999 ->q 19 and R 00
	
	
	
	
	
	
	
	public String getUsername(String fname,String lname,int yob) {
		
		int year = yob % 100;
		
		
		String username = fname +lname + year;
		return username;
		
	}

}
