package javainflearn;

import java.util.Scanner;

public class Code03 {
	
	public static void main(String[] args) {
//		String str = "Hello, java";
		String str = "Hello";
		
		String input;
		
		Scanner kb = new Scanner(System.in);
		
		System.out.print("Please type a string: ");
//		input = kb.nextLine();
		input = kb.next();
		
		
		if(str.equals(input)) {
			System.out.println("Strings match! :-)");
		} else {
			System.out.println("Strings do not match! :-(");
		}
		
		kb.close();
	}
}
