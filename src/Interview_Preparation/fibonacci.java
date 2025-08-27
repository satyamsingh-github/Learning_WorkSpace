package Interview_Preparation;

import java.util.Scanner;

public class fibonacci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		
		int input = scan.nextInt();
		
		int a = 0;
		int b = 1;
		
		for (int i=0; i<input ;i++) {
			System.out.println(a);  
		    int c = a+b;
		    a=b;
		    b=c;
		
		 
		 
		}
	}

}
