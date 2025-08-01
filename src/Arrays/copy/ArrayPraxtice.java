package Arrays.copy;

public class ArrayPraxtice {

	public static void main(String[] args) {

		int temp = 0;

		int[] arr = { 12, 0, 4, 8, 0, 3, 0, 13 };
		// int j = 0;
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {

				if (arr[i] == 0) { // arr[i]!=0 -->trailing zero
					temp = arr[i]; // temp = 12
					arr[i] = arr[j]; // 0
					arr[j] = temp; // 12
					// j++;
				}

			}

			System.out.println(arr[i]);
		}

	}
}
