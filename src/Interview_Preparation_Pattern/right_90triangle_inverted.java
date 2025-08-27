package Interview_Preparation_Pattern;

import java.util.Scanner;

public class right_90triangle_inverted {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		
		int num = scan.nextInt();
		
		for (int i=num; i>0 ; i--) {
			
			for (int j=i; j<num ; j++) {
				
				System.out.print(" ");
			}
			
			for (int j=i; j>0 ; j--) {
				
				System.out.print("*");
			}
			
			
			
			
			
			System.out.println();
			
		}
		
		
	}

}
