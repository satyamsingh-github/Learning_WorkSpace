package Interview_Preparation;

import java.util.Scanner;

public class armstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		
		String input = scan.nextLine();
		int inputNumeric = Integer. parseInt(input);
		
		int l = input.length();
		
		int  sum = 0;
		for (int i=0; i<l ;i++) {
			
			char num =input.charAt(i);
			int numericNum = Character.getNumericValue(num);
			
			sum = (int) (sum + Math.pow(numericNum, l));
			
		}
		
		System.out.print(sum);
		
		if (inputNumeric == sum) {
			
			System.out.print(" Fantastic Armstrong");
		}
		
		else  {
			
			System.out.print(" Not an Armstrong");
		}
		
		
	}

}
