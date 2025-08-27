package Interview_Preparation_Pattern;

import java.util.Scanner;

public class right_90triangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		
		int num = scan.nextInt();
		
		for (int i=0; i<num ; i++) {
			
			for (int j=i; j<=num-2 ; j++) {
				
				System.out.print(" ");
			}
			
			for (int j=0; j<=i ; j++) {
				
				System.out.print("*");
			}
			
			System.out.println();
			
		}
		
		
	}

}
