package JavaPractice;

public class ConditionalStat1 {

	public static void main(String[] args) {
		//If Statement
		int i = 40;
		if(i>5) {
			System.out.println("Number is real!");
		}
		//If Else Statement
		if(i==40) {
			System.out.println("Number is in loop");
		}else {
			System.out.println("Number is out of loop");
		}
		//If Else if Statement
		int balance = 00;
		if (balance >0) {
			System.out.println("Balance is minimum");
		}else if (balance >1000){
			System.out.println("Balance is maximum");
		}else  if(balance ==1000) {
			System.out.println("Balance is Equal");
       }else {
    	   System.out.println("Balance is minimum need to continue");
       }
		//Nested if Statement
		
		String day = "Sunday";
		if(day =="Sunday") {
			System.out.println("Today is Sunday!");
		}
		if (day =="Thursday") {
			System.out.println("Today is Thursday!");
		}
		if(day =="Saturday") {
			System.out.println("Today is Saturday!");
		}
		if(day =="Monday") {
			System.out.println("Today is Monday!");
		}
		else {
		System.out.println("Today is Holiday!");
		}
	
		
		//Switch Statement
		String color ="Blue";
		switch(color ) {
		 
		case"Black" :System.out.println("Color is Black");
		              break;
		case "Yellow" :System.out.println("Color is Yellow");
			         break;
		case "Blue": System.out.println("Color is Blue");
			        break;
		case "Orange" : System.out.println("Color is Orange");
			       break;
		case "White" :System.out.println("Color is White");
			       break;
		case "Red": System.out.println("Color is Red");
		           break;
		default: System.out.println("Color is Skyblue");
		
		
		
	}

}

}
