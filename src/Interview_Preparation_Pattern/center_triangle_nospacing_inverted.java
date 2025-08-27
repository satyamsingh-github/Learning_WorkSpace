package Interview_Preparation_Pattern;

import java.util.Scanner;

public class center_triangle_nospacing_inverted {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		
		int num = scan.nextInt();
		
		for (int i =num-1 ; i>=0 ; i--) {
			
			for (int j=i ;j<num ;j++) {
				
				System.out.print(" ");
			}
			
			for (int j=1 ;j<=2*i+1 ;j++) {
				
				System.out.print("*");
			}
			
		System.out.println();	
		}

	}

}
