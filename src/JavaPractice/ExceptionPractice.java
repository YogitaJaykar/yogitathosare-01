package JavaPractice;

public class ExceptionPractice {

	public static void main(String[] args) {
		ExceptionPractice E = new ExceptionPractice();
	//	E.ArithmaticException(10);
     //   E.NullPointerException();
		//E.NumberFormateException();
		//E.IndexOutOfBound();
		E.ArrayIndexOutOfBound();
		
		
	}
	/*public void ArithmaticException(int n1){
		System.out.println(n1/0);
	}
	public void NullPointerException() {
		String S = null;
		System.out.println(S.charAt(2));
	}
	public void NumberFormateException() {
		String S1 = "Yogita123";
		int a = Integer.parseInt(S1);
		System.out.println(a);
	}
	public void IndexOutOfBound() {
		String SS = "hjirfj";
		System.out.println(SS.charAt(40));
	}*/
	 
	public void ArrayIndexOutOfBound() {
		int arr[] = {10,50,80,40,60,20};
		System.out.println(arr[10]);
	}
	
	
	
	
}
 