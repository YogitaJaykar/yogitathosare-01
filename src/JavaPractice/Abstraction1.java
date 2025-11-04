package JavaPractice;

public class Abstraction1 {

	public static void main(String[] args) {
		Calculator C = new Calculator();
		System.out.println(C.getsqofnum(0.5f));
		Calculator1 C1 = new Calculator1();
		System.out.println(C1.interest(1000, 2, 10));

	}
}
class Calculator{
	public float getsqofnum ( float n1) {
		return n1*n1;
	}
	
}
class Calculator1{

	public int interest(int p , int t , int r) {
	return (p*r*t)/100;
	}
}