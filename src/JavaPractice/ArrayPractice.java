package JavaPractice;

public class ArrayPractice {

	public static void main(String[] args) {
		// Print array
		
		int arr[] = {10,20,30,60,30,60,50,30,20};
	/*	for(int i=0; i<=arr.length-1; i++) {
			System.out.println(arr[i]);
		}
		
		// Reverse Array
		for(int i=arr.length-1; i>=0; i--) {
			System.out.println(arr[i]);
		}
		
		//Find max Number
		int max = arr[0];
		for (int i = 0; i<=arr.length-1; i++) {
			if (arr[i]>max) {
				max = arr[i];
			}
		}
		System.out.println(max);
		}

	//Find min Number
	   int min = arr[0];
	   for (int i =0; i<=arr.length-1; i++) {
		   if (arr[i]<min) {
			   min = arr[i];
		   }
	   }
	   System.out.println(min);
}
	
		//Find sum of array
		int sum = 0;
		for (int i=0; i<=arr.length-1; i++) {
			sum +=arr[i];
		}
	
	System.out.println(sum);
	
}*/
	
		//Search an array element
		int search = 25;
		boolean found = false;
		for(int i=0; i<arr.length; i++) {
			if (arr[i]==search) {
				found = true;
				break;
			}
		}
			if (found) {
				System.out.println(" Found ");
			}else {
				System.out.println( " Not found ");
			}
		}
	}

