package Interview_Preparation;

import java.util.Arrays;

public class check_ArrayFirstRepeating {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr1 = {13,43,34,49,15,48};
		
		int[] arr2 = {19,13,33,43,12,11};
		
		for (int i=0 ; i<= arr1.length-1; i++) {
			
			for (int j=0 ; j<= arr1.length-1; j++) {
				
				if (arr1[i] == arr2[j]) {
					
					System.out.println(" First element repeating is: " + arr1[i]);
				}
			}
		}
	}

}
