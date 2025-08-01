package Arrays.copy;

public class AscendingArraybyMethod {

	public static int[] ScedArray(int[] x) {

		int temp = 0;
	
		for (int i = 0; i < x.length; i++) {

			for (int j = i + 1; j < x.length; j++) {

				if (x[i] > x[j]) {

					temp = x[i];

					x[i] = x[j];

					x[j] = temp;

				}

			}
		}

		return x;

	}

	public static void main(String[] args) {

		AscendingArraybyMethod test = new AscendingArraybyMethod();

		int arr[] = { 1, 1, 8, 9, 44 };

		int[] res = test.ScedArray(arr);

		for (int i = 0; i < res.length; i++) {

			System.out.println(res[i]);

		}

	}

}
