package Interview_Preparation;

import java.util.Arrays;
import java.util.Scanner;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		int input = 3;
		
		if (input<1)
		{
			
			System.out.println( input + " is not a Prime");	
			return;
		}
		
		
		for(int i = 2 ; i<=Math.sqrt(input); i++) {
			
			if (input % i == 0)
			{
				
				System.out.println( input + " is not a Prime");	
				return;
			}
			
			
		}
			System.out.println( input + " is a Prime");		
		
	
		
		

}
}
