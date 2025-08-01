package Array;

public class Secondsmallest {

	public static void main(String[] args) {

		int temp = 0;
		int array[] = { 45, 87, 23, 4, 5, 6 };

		for (int i = 0; i < array.length; i++) {

			for (int j = i + 1; j < array.length; j++) {

				if (array[i] > array[j]) {

					temp = array[i];
					array[i] = array[j];
					array[j] = temp;

				}

			}
		}

		System.out.print("the smallest second number is " + array[1]);

	}

}
