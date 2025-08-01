package Array;

public class DuplicateElemntarray {

	public static void main(String[] args) {

		int arr[] = { 23, 56, 76, 43, 22, 56, 6, 6, 23 };

		for (int i = 0; i < arr.length; i++) {

			for (int j = i + 1; j < arr.length; j++) {

				if (arr[i] == arr[j]) {

					System.out.println("duplictae ele " + arr[i]);
				}

			}

		}
	}

}
