package ArrayPractice.com;

import java.util.Scanner;

public class BasicsOfArray {

	public static void main(String[] args) {
		
		Scanner scan =new Scanner(System.in);
	
     System.out.println("pls enter the number in an array");
     
		int array[]= new int [5];
		
		for(int i=0;i<=array.length-1;i++) {
			
			array[i]= scan.nextInt();
			
		}
		System.out.println("the array of elements are :");
		
        for(int i=0;i<=array.length-1;i++) {
			
			
		}
	
		
	}

}
