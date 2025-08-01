package Array;

public class UpperCaseCharInArray {

	public static void main(String[] args) {

		char arr[] = { 'w', 'O', 'i', 'r', 'Q' };

		for (int i = 0; i < arr.length; i++) {

			if (Character.isUpperCase(arr[i])) {

				System.out.println(arr[i]);

			}

		}

	}

}
