package JavaPractice;

public class Employee {

	public static void main(String[] args) {
		Company C = new Company("TCS" , 20000 , 30);
         System.out.println(C.age);
         System.out.println(C.Name);
         System.out.println((C.Salary));
         C.Travelling();
         C.working();
	}

}
class Company{
	String Name;
	 int Salary ;
	  int age ;
public void working() {
System.out.println("Employee are working");
	  }
public void Travelling() {
	System.out.println("Employee are Travelling");
}
public Company(String S , int L , int a) {
	Name = S;
	Salary = L;
	age = a;
}
}
