package JavaPractice;

public class JavaErrors {
public static void main(String[] args) {
		multiplication M = new multiplication();
		M.cal(25, 700);
}
}
class multiplication{
	public void cal(int n1 , int n2) {
		System.out.println(n1*n2);
		cal(n1 , n2);
	}
}