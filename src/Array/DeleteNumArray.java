package Array;

public class DeleteNumArray {

	public static void main(String[] args) {

		int arr[] = { 23, 54, 65, 334, 6, 6, 554, 3 };

		int num = 54;

		for (int i = 0; i < arr.length; i++) {

			if (num == arr[i]) {

				for (int j = i; j < arr.length - 1; j++) {

					arr[j] = arr[j + 1];

				}
				break;

			}

		}

		for (int i = 0; i < arr.length - 1; i++) {

			System.out.println(arr[i]);

		}

	}

}
