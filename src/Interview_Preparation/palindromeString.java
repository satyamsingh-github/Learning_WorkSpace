package Interview_Preparation;

import java.util.Scanner;

public class palindromeString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
				
		String input = scan.nextLine();		
		String reversedInput = "";
		
		System.out.println("Original String :" + input);
		
		for(int i = input.length()-1 ; i>= 0; i--) {
			
			reversedInput = reversedInput + input.charAt(i);
		}
		if (reversedInput.equals(input)) {
			
			System.out.println( input + " is a Palindrome");	
		}

	}
}
