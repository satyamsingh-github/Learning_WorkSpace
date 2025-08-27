package Interview_Preparation_Pattern;

import java.util.Scanner;

public class number_increasing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		
		int num = scan.nextInt();
		
		int digit = 1;
		
		for(int i=0; i<num ; i++) {
			
			for (int j=num-i; j>0 ;j--) {
				
				System.out.print(" ");
			}
			
			for (int j=0; j<=i; j++) {
				
				int temp = digit;
				
				if (digit%5==0) {
					
					System.out.print(digit*digit + " ");
					
				}
				
				else {
				
				System.out.print( digit + " ");
				
				}
				
				digit =temp;
				digit++ ;
			}
			
		System.out.println();	
		}
		

	}

}
