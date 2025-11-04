package JavaPractice;

public class ThisKeyword {

	public static void main(String[] args) {
		ThisKeyword T = new ThisKeyword();
		System.out.println(T.hashCode());
		T.testaddition(10, 20);

	}
public void testaddition(int n1 , int n2) {
	System.out.println(n1 + n2);
	System.out.println(this.hashCode());
}
}
