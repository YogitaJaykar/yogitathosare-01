package JavaPractice;

public  class Exampleofabstract {

	public static void main(String[] args) {
		Teacher T = new Teacher();
		T.playing();
		T.working();
		
	}

}
abstract class Boys{
	public void working(){
		System.out.println("Boys are working!");
		}
	public abstract void playing(); 
		
	
}
class Teacher extends Boys{

	@Override
	public void playing() {
		System.out.println("Working!");
		
	}
	
}