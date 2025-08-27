package Interview_Preparation;

import java.util.Arrays;

public class secondHighest_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr1 = {11,43,34,43,11,46};
		
		Arrays.sort(arr1);
		
		System.out.println("Second Highest: " + arr1[arr1.length-2]);
		
		
	}

}
