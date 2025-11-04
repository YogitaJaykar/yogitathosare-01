package JavaPractice;

public class ArrayExample {

	public static void main(String[] args) {
		
		int a[]= {30, 50 , 30, 50, 90, 45, 70};
	/*	for(int i=a.length-1; i>=0; i--) {
		System.out.println(a[i]);

	}
		//Occurance of 50
		int cnt =0 ;
		for(int i=0; i<a.length; i++) {
			if (a[i]==50) {
				cnt++;
			}
			}
		System.out.println(cnt);
		}*/
		//2D array
		int x []= {10,20,30};
		int y []= {40,50,60};
		for(int i =0; i<3; i++) {
			System.out.println (x[i]);
		}
			for(int j =0; j<3; j++) {
				System.out.println(y[j]);
			}
		
	}	

}