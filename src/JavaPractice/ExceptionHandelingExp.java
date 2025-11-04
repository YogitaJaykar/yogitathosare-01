package JavaPractice;

public class ExceptionHandelingExp {

	public static void main(String[] args) {
	try {	
		int a =10;
		int b = 0;
		int result = a/b;
		System.out.println(result);
	}
	catch(ArithmeticException E) {
		System.out.println("Execute when Arithmatic Exception got!");
	}catch (Exception E) {
		System.out.println("Execute when Exception got!");
	}finally{
		System.out.println("Always Execute!");
	}
}
	}
	
	
	
	
	

