package Arrays.copy;

import java.util.Scanner;

public class ArrayBasics {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the size of an array");
		
		int size=sc.nextInt(); //8
		System.out.println("Enter the elements array");
		
		int[] x=new int[size];
		
		for (int i = 0; i < x.length; i++) {
			x[i]=sc.nextInt();
		}
		
		System.out.println("Array Elements");
		
		for (int i = 0; i < x.length; i++) {
			System.out.println(x[i]);
		}

	}

}
