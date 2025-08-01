package Arrays.copy;

import java.util.Scanner;

public class ArraySumindex {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		System.out.println("pls enter the num from index 1 to 5");
		int num = scan.nextInt();
		int sum = 0;
		int array[] = { 10, 20, 30, 45, 85, 79 };

		for (int i = 0; i < num; i++) {
			sum += array[i];

		}

		System.out.println(sum);
	}

}
