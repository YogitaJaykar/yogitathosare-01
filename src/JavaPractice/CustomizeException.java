package JavaPractice;

public class CustomizeException {

	public static void main(String[] args) {
		CustomizeException C = new CustomizeException();
		C.CheckUserEligibilityForVote(10, "inDia");
}
	public void CheckUserEligibilityForVote(int age , String Country) {
		if(age <18) {
			throw new NullPointerException("Please wait!");
		}
		if (Country.equalsIgnoreCase("India")){
			System.out.println("You are welcome!");
		}
	}

}
class MyException extends CustomizeException{
	public MyException(String msg) {
		super();
	}
}
