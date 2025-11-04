package JavaPractice;

public class Constructor {

	public static void main(String[] args) {
		Test T = new Test(10);
		
         System.out.println("value of a: "+ T.a);
         System.out.println("value of f: "+ T.f);
         System.out.println("value of string: "+ T.str);
         }
}

class Test{
		int a;
		float f ;
		String str;
		Test(int a){
			this.a = 10;
		}
	 }

	


