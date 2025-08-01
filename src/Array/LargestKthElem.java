package Array;

public class LargestKthElem {

	public static void main(String[] args) {

		int arr[] = { 12, 34, 67, 3, 3, 55, 87 };
		int k = 4;

		int temp = 0;
		for (int i = 0; i < arr.length; i++) {

			for (int j = i + 1; j < arr.length; j++) {

				if (arr[i] < arr[j]) {

					temp = arr[i];

					arr[i] = arr[j];

					arr[j] = temp;

				}

			}

			if (i == k - 1) {

				System.out.println( "largest el "+arr[i]);
				break;

			}
		}

	}

}
