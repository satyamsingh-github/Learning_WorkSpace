package Interview_Preparation;

import java.util.Scanner;

public class duplicateString {
    
        public static void main(String[] args) {
    		Scanner scan = new Scanner(System.in);
    		String input = scan.nextLine();	
    		
            System.out.println("Duplicate characters:");

            for (int i = 0; i < input.length(); i++) {
                for (int j = i + 1; j < input.length(); j++) {
                    if (input.charAt(i) == input.charAt(j)) {
                    	 
                    	 System.out.print(input.charAt(i));
                        break;  // stop inner loop after finding a duplicate
                    }
                }
            }
        }
    }


