package Interview_Preparation;

import java.util.Arrays;

public class sorting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr1 = {11,43,34,78,65,46};
		
		for (int i=0; i<=arr1.length-1; i++) {
			
			for (int j=i+1 ; j<=arr1.length-1 ; j++) {
				
				if(arr1[j]< arr1[i]) {
					
					int temp = arr1[i];
					arr1[i] = arr1[j];		
					arr1[j] = temp;
					
				}
			}
		}
		
		System.out.println(Arrays.toString(arr1));
		

	}

}
