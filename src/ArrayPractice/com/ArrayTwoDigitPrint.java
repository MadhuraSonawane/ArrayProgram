package ArrayPractice.com;

public class ArrayTwoDigitPrint {

	public static void main(String[] args) {

		int arr[] = { 12, 5, 76, 45, 78, 3, 9, 23, 100 };

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] > 9 && arr[i] < 100) {

				System.out.println ("Two digit no present in array " + arr[i]);

			}

		}

	}

}
