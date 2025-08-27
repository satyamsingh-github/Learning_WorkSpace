package Interview_Preparation;

import java.util.Scanner;

public class replceWhiteSpace { 
	
    public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		String input = scan.nextLine();	
		
		String result = input.replace(" ", "");
		
		System.out.println("Without whitespaces: '" + result + "'");
				
				
    }
}
