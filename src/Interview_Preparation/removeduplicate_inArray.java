package Interview_Preparation;

import java.util.Arrays;

public class removeduplicate_inArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr1 = {11,43,34,43,11,46};
		
		for (int i=0; i<=arr1.length-1; i++) {
			
			for (int j=i+1 ; j<=arr1.length-1 ; j++) {
				
				if(arr1[j] == arr1[i]) {
					
				System.out.println(" Duplicate Value of " + arr1[i] + " exists.");	
					
				}
			}
		}
		
		System.out.println(Arrays.toString(arr1));
		

	}

}
