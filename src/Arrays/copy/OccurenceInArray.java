package Arrays.copy;

import java.util.Scanner;

public class OccurenceInArray {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		System.out.println(" pls add the num which you want search");

		int num = scan.nextInt();

		int arr[] = { 34, 87, 87, 66, 54, 87 };

		int occ = 0;

		for (int i = 0; i < arr.length; i++) {

			if (num == arr[i]) {

				occ++;

			}

		}
		
// for searching num present or not in array
		/*
		 * if (occ == 1) { System.out.print("num present in array"); } else {
		 * System.out.println("num is not present in array"); }
		 */
	}
}
