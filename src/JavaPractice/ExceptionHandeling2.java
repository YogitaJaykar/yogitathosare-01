package JavaPractice;

public class ExceptionHandeling2 {

	public static void main(String[] args) {
		ExceptionHandeling2 E = new ExceptionHandeling2();
		E.calculate(10, 0, null, "Yogita");
	}
  public void calculate(int n1 , int n2 , String S ,String S1)throws ArithmeticException, NullPointerException,StringIndexOutOfBoundsException {
	int result = n1/n2;
	System.out.println(S.charAt(10));
	System.out.println(S1.charAt(20));
}
}
