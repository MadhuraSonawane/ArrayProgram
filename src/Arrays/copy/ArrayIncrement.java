package Arrays.copy;

public class ArrayIncrement {

	public static void main(String[] args) {

		int array[] = { 6, 3, 9, 1, 2, 8, 4, 5 };

		for (int i = 0; i < array.length; i++) {

			array[i] = array[i] * array[i];

			System.out.println(array[i]);

		}

	}

}
