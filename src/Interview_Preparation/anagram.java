package Interview_Preparation;

import java.util.Arrays;

public class anagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1 ="car ";
		String s2 ="rac ";
		
		s1=s1.replaceAll(" ", "").toLowerCase();
		s2=s2.replaceAll(" ", "").toLowerCase();
		
		if(s1.length()!=s2.length()) {
			
			System.out.println("Not an anagram");
			
		}
		
		char[] arr1= s1.toCharArray();
		char[] arr2= s2.toCharArray();
		
		
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		
		if (Arrays.equals(arr1, arr2)) {
			
			System.out.println("Anagram");
		}
		
		else {
			System.out.println("Not an anagram");
			
		}

	}

}
