package JavaPractice;

public class ExceptionHandeling1 {

	public static void main(String[] args) {
	/*	try {
		String S = null;
		System.out.println(S.length());
		}catch(NullPointerException E) {
			System.out.println("Execute when got nullPointer exception!");
		}catch(Exception E) {
			System.out.println("Execute when exception got!");
		}finally {
			System.out.println("Always Execute!");
		}
		
		// Number formate Exception
		try { 
		String S1 = "Yogita123";
		int a = Integer.parseInt(S1);
    	 System.out.println(a);
		}catch(NumberFormatException E) {
			System.out.println("Execute when NumberFormate Exception!");
		}catch(Exception E) {
			System.out.println("Execute");
		}finally {
			System.out.println("Always Execute!");
		}
		
		//Index out of Bounds Exception
	try {
		String S2 = "Yogita";
		System.out.println(S2.charAt(15));
		}catch(Exception E) {
			System.out.println("Execute when Exception got!");
		}finally {
			System.out.println("Always Excute!");
		}*/
		
		// Array Index out of Bound
		try {
		int arr [] = {100,600, 609, 764, 447,865};
		System.out.println(arr[10]);
	}catch(Exception E) {
		System.out.println("Excute when got exception!");
	}finally {
		System.out.println("Always Excute");
	}
	}
}