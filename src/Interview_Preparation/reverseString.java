package Interview_Preparation;

import java.util.Scanner;

public class reverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
				
		String input = scan.nextLine();		
		String reversedInput = "";
		
		System.out.println("Original Data :" + input);
		
		for(int i = input.length()-1 ; i>= 0; i--) {
			
			reversedInput = reversedInput + input.charAt(i);

			
		}
		
		System.out.println("Original Data :" + reversedInput);
		

	}

}
