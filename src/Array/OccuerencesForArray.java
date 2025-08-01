package Array;

import java.util.Scanner;

public class OccuerencesForArray {
	
	public static int numberOfOcurr(int[] array, int element) {

		int occ = 0;

		for (int num : array) {

			if (num == element) {
				occ++;

			}

		}
		return occ;
	}

	public static void main(String[] args) {
		
		
		Scanner scan = new Scanner(System.in);

		System.out.println("welcome to the find occurences of number in array");

		int[] array = new int[6];

		System.out.println("pls enter the input number");

		for (int i = 0; i <= array.length - 1; i++) {

			array[i] = scan.nextInt();

		}
		/*
		 * // // System.out.println("input enteres :"); // // for (int i = 0; i <=
		 * array.length - 1; i++) { // // System.out.print(array[i] + " "); //
		 * System.out.println(); // // }
		 */        
		System.out.println("pls enter the number which you want to search");

		int element = scan.nextInt();

		System.out.println();

		int finalOcc = numberOfOcurr(array, element);

		System.out.println("number of occ is :" + finalOcc);

	}

	
}
