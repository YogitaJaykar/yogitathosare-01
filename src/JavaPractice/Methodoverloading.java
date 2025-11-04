package JavaPractice;

public class Methodoverloading {

	public static void main(String[] args) {
		Employee1 E = new Employee1();
		E.add1();
		E.add(0.2f, 0.6f);
		E.add(20, 60);
	}

}
class EmployeeOfTcs{
public void add1() {
		System.out.println("Addition :" + (10+10));
	}
	public void add(int a ,int b) {
		System.out.println("Addition :" + (a+b));
	}
	
}
class Employee1 extends EmployeeOfTcs{
	public void add(float a ,float b) {
		System.out.println("Addition :" + (a+b));
	}
}