package Arrays.copy;

public class MaxInArrayBycallingmethod {

	static int MaxNumArray(int arr[]) {

		int max = arr[0];  

		for (int i = 0; i < arr.length; i++) {

			for (int j = i + 1; j < arr.length; j++) {

				if (arr[i] < arr[j]) {

					max = arr[j];

				}

			}

		}
		return max;
	}

	public static void main(String[] args) {

		int a[] = { 12, 45, 76, 45, 112 };

		int res = MaxInArrayBycallingmethod.MaxNumArray(a);

		System.out.println(res);

	}

}
