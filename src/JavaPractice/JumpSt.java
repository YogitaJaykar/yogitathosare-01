package JavaPractice;

public class JumpSt {

	public static void main(String[] args) {
		int i = 0;
		/*
		 * for (int i= 1; i<=10; i++) { if (i==6) { break;
		 * 
		 * } System.out.println(i);
		 * 
		 * while(i<=20) { i++; if (i==5) { break; } System.out.println(i);
		 * 
		 * do { i++; if (i==7) { break; } System.out.println(i);
		 * 
		 * }while(i<=10);
		 * 
		 * 
		 * for (i=0; i<=10; i++) { if (i==5) { continue; } System.out.println(i); do {
		 * i++; if(i==5) { continue; } System.out.println(i); }while(i<=10);
		 */

		while (i <= 10) {
			i++;
			if (i == 7) {
				continue;
			}
			System.out.println(i);
		}

	}

}
