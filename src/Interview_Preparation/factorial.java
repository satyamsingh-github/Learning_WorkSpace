package Interview_Preparation;

import java.util.Scanner;

public class factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		
		int input = scan.nextInt();
		
		long fact =1;
		
		for(int i=1; i<=input ; i++) {
			
			fact =fact*i;
			
		}
		
		System.out.println(fact);
	}

}
