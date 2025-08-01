package Arrays.copy;

import java.util.Scanner;

public class FindPrimeInArray {

	public static void main(String[] args) {

		int count = 0;

		int array[] = { 2,5,7,4,8,9,13};

		for (int i = 0; i < array.length; i++) {

			for (int k = 2; k <= array[i]; k++) {

				if (array[i] % k == 0) {
					count++;

				}
			}
	
				if (count == 2) {
					System.out.println(array[i]);
				
			}

		}

	}
}

