package Array;

import java.util.Scanner;

public class LargestNumber {

	public static void main(String[] args) {
		
		
		Scanner sc =new Scanner(System.in);
		
		System.out.print("pls enter the numbers");
			
		int arr[] = new int[5];
			
		for( int i=0; i< arr.length;i++) {
			
			arr[i]=sc.nextInt();
			
		}
		
		int largestnum = arr[0];
		
		for(int i=1;i<arr.length;i++) {
			
			if(largestnum < arr[i]) {
				
				largestnum =arr[i];
				
			}
			
		}	
		System.out.println(largestnum +" is a largest number");
	}

}
