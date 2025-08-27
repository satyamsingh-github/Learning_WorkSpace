package Interview_Preparation_Pattern;

import java.util.Scanner;

public class center_triangle_space {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		
		int num = scan.nextInt();
		
		for (int i=0; i<num ; i++) {
			
			
			for (int j = num ;j>=i ; j--) {
				
				 System.out.print(" ");
				
			}
			
			for (int j = 1 ;j<=i ; j++) {
				
				 System.out.print("* ");
				
			}
			
			 System.out.println();
			
		}
		
	}

}
