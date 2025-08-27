package Interview_Preparation;

public class nonRepeatedCharacters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s1 = "repeated"; 
		
		for (int i=0;i<s1.length();i++) {
		
			char c= s1.charAt(i);
			
			if(s1.indexOf(c) == s1.lastIndexOf(c)) {
				
				System.out.println(c);
				break;
			}
		
		
		
		}
		
	}

}
