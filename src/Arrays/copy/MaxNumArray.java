package Arrays.copy;

public class MaxNumArray {

	public static void main(String[] args) {

		int array[] = { 34, 67, 5, 43, 24, 80 };

		int max = array[0];

		for (int i = 0; i < array.length; i++) {

			for (int j = 1; j < array.length; j++) {

				if (array[0] < array[j]) {

					array[0] = array[j];

				}

			}

		}
		System.out.println(array[0]);
	}
}
