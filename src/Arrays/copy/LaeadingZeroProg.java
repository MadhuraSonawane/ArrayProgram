package Arrays.copy;

public class LaeadingZeroProg {

	public static void main(String[] args) {

		int arr[] = { 0, 0, 0, 0, 3, 6, 8, 4, 9 };

		int newArr[] = new int[arr.length];

		int n = arr.length;

		int index = 0;

		for (int i = 5; i < arr.length; i++) {

			if (arr[i] != 0) {

				newArr[index] = arr[i];

				index++;

				if (index < n) {
					newArr[index] = 0;

					index++;

				}

			}

		}

		for (int i = 0; i < newArr.length; i++) {

			System.out.println(newArr[i]);

		}

	}

}
