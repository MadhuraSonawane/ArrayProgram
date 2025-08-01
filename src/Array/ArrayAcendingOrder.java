package Array;

import java.util.Scanner;

public class ArrayAcendingOrder {

	public static void main(String[] args) {

		int array[] = { 2, 5, 35, 6, 324, 25 };

		int temp = 0;

		for (int i = 0; i <= array.length - 1; i++) {

			for (int j = i + 1; j <= array.length - 1; j++) {

				if (array[i] > array[j]) {

					temp = array[i];

					array[i] = array[j];
					array[j] = temp;
				}

			}

		}

		for (int arr : array) {

			System.out.println(arr);

		}

	}
}
