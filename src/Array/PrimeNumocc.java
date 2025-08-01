package Array;

public class PrimeNumocc {

	public static void main(String[] args) {

		int array[] = { 5, 7, 4, 8, 9, 13, 23, };

		for (int i = 0; i < array.length; i++) {

			int count = 0;

			for (int k = 2; k < array[i]; k++) {

				if (array[i] % k == 0) {

					count++;
					break;

				}

			}

			if (count == 0) {

				System.out.println(array[i]);
			}
		}
	}
}
