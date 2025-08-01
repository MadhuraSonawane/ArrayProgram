package Array;

import java.util.Iterator;

public class removeDuplicatefromarray {

	public static void main(String[] args) {

		int arr[] = { 1, 1, 2, 4, 4, 6, 8, 8, 9, 9 };

		int n = arr.length;

		int newArr[] = new int[n];

		int j = 0;

		for (int i = 0; i < arr.length - 1; i++) {

			if (arr[i] != arr[i + 1]) {

				newArr[j] = arr[i];

				j++;
			}

		}

		newArr[j] = arr[n - 1];

		for (int i = 0; i < newArr.length; i++) {
			System.out.println(newArr[i]);
		}

	}

}
