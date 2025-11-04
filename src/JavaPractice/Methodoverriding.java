package JavaPractice;

public class Methodoverriding {

	public static void main(String[] args) {
		Maths2 M = new Maths2();
		Maths1 M1 = new Maths1();
		Math C = new Math();
		System.out.println(M1.Calculate(20,5));
		System.out.println(M.Calculate(10, 5));
		System.out.println(C.Calculate(100, 20));
		}
}
class Math{
	public int Calculate (int a , int b ) {
		return a/b;
	}
	}
class Maths1 extends Math{
	public int Calculate (int a , int b ) {
		return a/b;
	}
}
class Maths2 extends Math{
	public int Calculate (int a , int b ) {
		return  a/b;
	}
}