package JavaPractice;

public class Inheritance {

	public static void main(String[] args) {
		ChildA C = new ChildA();
		System.out.println(C.a);
		System.out.println(C.b);
		System.out.println(C.c);
		System.out.println(C.d);
		C.Playing();
		C.Working();
		ChildB C1 = new ChildB();
		C1.Eating();
		ChildC C2 = new ChildC();
		C2.Walking();
	}

}
class ParentA{
	int a = 10;
	int b = 20;
	int c = a + b;
	
	public void Working() {
		System.out.println("Parent is old!");
	}
}
class ChildA extends ParentA{
	int d = 50;
	public void Playing () {
		System.out.println("Child is young!");
	}
}
class ChildB extends ParentA{
	public void Eating () {
		System.out.println("Child is eating!");
	}
}
class ChildC extends ChildB{
	public void Walking () {
		System.out.println("Child is walking!");
	}
}









