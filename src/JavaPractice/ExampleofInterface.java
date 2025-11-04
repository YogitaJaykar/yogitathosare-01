package JavaPractice;

public class ExampleofInterface {

	public static void main(String[] args) {
		Doctor D = new Doctor();
		D.test();
		D.test1();
		System.out.println(D.a);

	}

} 
interface Patient{
	int a = 10;
	
	public abstract void test();
	
}
class Doctor implements Patient{

	public  void test() {
		System.out.println("jhfh");
	}
	public  void test1() {
		System.out.println("jfdnhhjfd");
	}
	
}