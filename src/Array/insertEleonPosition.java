package Array;

public class insertEleonPosition {

	public static void main(String[] args) {

		int array[] = { 23, 45, 34, 2, 5 };

		int pos = 4;

		int element = 100;

		for (int i = array.length - 1; i > pos - 1; i--) {

			array[i] = array[i - 1];

		}

		array[pos - 1] = element;

		for (int i : array) {

			System.out.println(i);

		}

	}

}
