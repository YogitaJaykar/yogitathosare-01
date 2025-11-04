package JavaPractice;

public class stringMethods {

	public static void main(String[] args) {
		String s = "Welcome to Thosare house!";
		String s1 = "Akash Thosare!";
		String S = "akasH thosARe!";
		String S1 = "";
		String S2 = "@$%E%567k;ljk678hjv866";
		System.out.println(s.charAt(3));
		System.out.println(s.compareTo(s1));
		System.out.println(s1.compareTo(s));
		System.out.println(s.compareToIgnoreCase(s1));
		System.out.println(s.concat(s1));
		System.out.println(s.contains(s1));
		System.out.println(s.contains(s));
		System.out.println(s.contentEquals(s1));
		System.out.println(s.endsWith("use!"));
		System.out.println(s.equals(s1));
		System.out.println(s1.equalsIgnoreCase(S));
		System.out.println(s.indexOf('t'));
		System.out.println(s.indexOf(s));
		System.out.println(s.indexOf('e', 4));
		System.out.println(s.indexOf('e', 7, 23));
		System.out.println(S1.isBlank());
		System.out.println(S1.isEmpty());
		System.out.println(s.lastIndexOf('a'));
		System.out.println(s.lastIndexOf(s));
		System.out.println(s.length());
	//	System.out.println(s.repeat(5));
		System.out.println(s.replace('e', 'y'));
		System.out.println(S2.replaceAll("[^0-9]", ""));
		String a[]= s.split("e");
	//	for(int i = 0; i<=s.length(); i++) {
		//	System.out.println(a[i]);
		//}
		
		System.out.println(s.substring(5, 10));
		char a1[] = S.toCharArray();
		for(char c : a1) {
			System.out.println(c);
		}
		
		
		
		
		
		
		
	}

}
