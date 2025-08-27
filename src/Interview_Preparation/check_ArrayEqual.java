package Interview_Preparation;

import java.util.Arrays;

public class check_ArrayEqual {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr1 = {11,43,34,43,11,46};
		
		int[] arr2 = {11,41,34,43,11,46};
		
		Arrays.sort(arr2);
		Arrays.sort(arr1);
		
		
		if (Arrays.equals(arr2, arr1)) {
		System.out.println("arrays are equal");
		
		}
		
		else {
			System.out.println("arrays are not equal");
			
			}
	}

}
