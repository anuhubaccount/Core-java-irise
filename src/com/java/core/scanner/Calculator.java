package com.java.core.scanner;
import java. util.Scanner;

public class Calculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =new Scanner(System.in);
		System.out.println("enter value of a : ");
		
		int a=sc.nextInt();	
		System.out.println("enter value of b: ");
          
          int b=sc.nextInt();
		  int  sum = a +b;
		  System.out.println("sum is : "+sum);
		  
		  int sub =a-b;
		  System.out.println("subtraction is : "+ sub);
	}

}
