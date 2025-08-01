package Array;


import java.util.HashSet;

public class DuplicateEleArray {

	public static void main(String[] args) {

		int arr[] = { 2, 3, 4, 4, 3, 2, 5, 7, 8, 9, 9, 9,4,4,2,2 };

		HashSet<Integer> hs = new HashSet<Integer>();

		for (int i = 0; i < arr.length; i++) {

			for (int j = i + 1; j < arr.length; j++) {

				if (arr[i] == arr[j] && (i != j)) {

					hs.add(arr[j]);
					break;

				}

			}

		}

		for (Integer integer : hs) {

			System.out.println(integer);

		}

	}

}
