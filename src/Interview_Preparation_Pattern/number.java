package Interview_Preparation_Pattern;

import java.util.Scanner;

public class number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		
		int num = scan.nextInt();

		for(int i=0; i<num ; i++) {
			
			for (int j=num-i; j>0 ;j--) {
				
				System.out.print(" ");
			}
			
			for (int j=1; j<=2*i+1; j++) {
				
				System.out.print("1");
				
				
			}
			
		System.out.println();	
		}
		

	}

}
