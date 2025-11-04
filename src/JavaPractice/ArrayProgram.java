package JavaPractice;

public class ArrayProgram {

	public static void main(String[] args) {
		//print Array
		int arr [] = {10,20, 40, 60 ,45, 20, 10 ,70 ,80, 30 , 20};
	/*	for (int i = 0; i<arr.length; i++) {
			System.out.println(arr[i]);
		
		// Reverse Print
		for (int i=arr.length-1; i>=0; i--) {
			System.out.println(arr[i]);
		
		//Sum of Array elements
		int sum = 0;
		for (int i = 0; i<arr.length; i++) {
			sum +=arr[i]; 
	}
		System.out.println(sum);
		
		//Find Maximum No from Array
		int max =0;
		for(int i=0; i<arr.length; i++) {
			if(arr[i] > max) {
				max = arr[i];
			}
		}
		System.out.println(max);*/
		
		//Minimum Number
		int min = 1;
		for(int i=1; i<arr.length; i++) {
			if(arr[i]<min) {
				min = arr[i];
			}
		}
		System.out.println(min);
}
}