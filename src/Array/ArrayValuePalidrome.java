package Array;

import java.util.Iterator;

public class ArrayValuePalidrome {

	public static void main(String[] args) {

		int[] array = { 121, 567, 898, 876, 987, 111 };

		int[] arrayN = new int[array.length];

		for (int i = 0; i < array.length; i++) {

			arrayN[i] = array[i];
		}

		for (int i = 0; i < array.length; i++) {

			int r = 0;
			int rev = 0;

			while (array[i] > 0) {

				r = array[i] % 10;

				rev = rev * 10 + r;

				array[i] = array[i] / 10;

			}
			if (rev == arrayN[i]) {

				System.out.println("palindrome no " + arrayN[i]);
			}

		}

	}

}
