package Arrays.copy;

public class isArrayempty {

	public static void main(String[] args) {

		int arr[] = { 34, 56, 43, 67, 54, 55 };

		int first = arr[0];
		int n = arr.length;

		System.out.println(first);
		System.out.println(arr[n - 1]);

		if (arr.length == 0) {

			System.out.println("array is empty");

		} else {

			System.out.println("not empty");
		}

	}

}
