package JavaPractice;

public class MultipleConstructor {

	public static void main(String[] args) {
     MultipleConstructor M = new MultipleConstructor(10, 20 ,30);
	}
public MultipleConstructor() {
	
	System.out.println("Default constructor!");
}
  MultipleConstructor(int a) {
	 this();
	System.out.println("Single parameter constructor!");
}
  MultipleConstructor(int a, int b) {
	 this(a);
	 System.out.println("Two parameter constructor!");
 }
  MultipleConstructor(int a , int f , int c) {
	 this(a , (f));
	 System.out.println("Three parameter constructor!");
 }
}
