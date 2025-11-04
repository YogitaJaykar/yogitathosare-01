package JavaPractice;

public class StringProgram1 {

	public static void main(String[] args) {
		String s = "Welcome to Pune Akash!";
		//Print String
		for(int i=0; i<s.length(); i++) {
			System.out.println(s.charAt(i));
		}
		
		//Reverse String
		for(int i=s.length()-1; i>0; i--) {
			System.out.println(s.charAt(i));
		}

		//Vowels in strings
		// a , e ,i ,o ,u
		int cnt = 0;
	/*	for(int i=0; i <s.length(); i++) {
			if(s.charAt(i)=='a' || s.charAt(i)=='e' || s.charAt(i)=='i' || s.charAt(i)=='o' || s.charAt(i)=='u') {
				cnt++;
			}
		} 
		System.out.println(cnt);*/
	
	for(int i=0; i <s.length(); i++) {
		if(s.charAt(i)!='a' && s.charAt(i)!='e' && s.charAt(i)!='i' && s.charAt(i)!='o' && s.charAt(i)!='u') {
			cnt++;
		}
		}
	System.out.println(cnt);
	}
}