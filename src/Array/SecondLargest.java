package Array;

public class SecondLargest {

	public static void main(String[] args) {

		int temp = 0;

		int array[] = { 45, 98, 5, 7, 87, 4 };

		for (int i = 0; i < array.length; i++) {

			for (int j = i + 1; j < array.length; j++) {

				if (array[i] < array[j]) {
                 	temp = array[i];
					array[i] = array[j];      // swappinglogic
					array[j] = temp;

				}

			}
		}
		System.out.print(array[1]);
	}
}
