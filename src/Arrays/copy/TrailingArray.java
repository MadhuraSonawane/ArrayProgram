package Arrays.copy;

public class TrailingArray {

	public static void main(String[] args) {

		int arr[] = { 15, 0, 24, 64, 0, 0, 8, 9 };
		int n = arr.length;
		int index = n - 1;

		int res[] = new int[n];

		for (int i = n - 1; i > 0; i--) {
            if (arr[i] != 0) {

				res[index] = arr[i];

				index--;

			}
		}
		for (int i = 0; i < res.length; i++) {
			System.out.print(res[i] + " ");

		}

	}

}
