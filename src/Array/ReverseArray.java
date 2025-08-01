package Array;

import java.util.Scanner;

public class ReverseArray {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.println("Please enter the 5 number for array");

		final int array[] = new int[5];

		for (int i = 0; i <= array.length - 1; i++) {

			array[i] = scan.nextInt();

		}
		System.out.println("array element");

		for (int i = 0; i <= array.length - 1; i++) {

			System.out.print(array[i] + " ");

		}
		System.out.println();
		System.out.println("reverse array element");

		for (int i = array.length - 1; i >= 0; i--) {

			System.out.print(array[i] + " ");

		}

	}

}
