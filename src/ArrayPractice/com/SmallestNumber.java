package ArrayPractice.com;

import java.util.Scanner;

public class SmallestNumber {

	public static void main(String[] args) {
	
			Scanner sc =new Scanner(System.in);
			
			System.out.println("pls enter the numbers");
				
			int array[] = new int[5];
				
			for( int i=0; i<= array.length-1;i++) {
				
				array[i]=sc.nextInt();
				
			}
	
	       int SmallestNum=array[0];
	
	       for(int j=0; j<=array.length-1;j++) {
		
		
		    if(SmallestNum >= array[j]) {       
			
			SmallestNum =array[j];
				
	}
	
	}
	System.out.println(SmallestNum +" is a smallest num");
	}
}
