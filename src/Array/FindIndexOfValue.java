package Array;

public class FindIndexOfValue {

	public static void main(String[] args) {

		int arr[] = { 12, 5, 6, 4, 3, 6 };
		System.out.println(FindIndex(arr, 7));

	}

	public static int FindIndex(int[] arr, int value) {
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == value) {
				return i;
			}
		}
		return -1;

	}

}
