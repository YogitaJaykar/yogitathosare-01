package JavaPractice;

public class Encapsulation {

	public static void main(String[] args) {
		Javabean J = new Javabean();
		J.setN1(50);
		System.out.println(J.getN1() + J.getN2());
		
	}

}
class Javabean{
	private int n1 = 10 ;
	public int getN1() {
		return n1;
	}
	public void setN1(int n1) {
		this.n1 = n1;
	}
	public int getN2() {
		return n2;
	}
	final int n2 = 10 ;
	
	}
	
	
