package Array;

public class mergeArrray {

	public static void main(String[] args) {

		int a[] = { 12, 4, 5, 6 };

		int b[] = { 2, 6, 8, 5, 33, 5 };

		int n1 = a.length;
		int n2 = b.length;

		int n3 = n1 + n2;

		int arr[] = new int[n3];

		for (int i = 0; i < a.length; i++) {

			arr[i] = a[i];
		}

		for (int i = 0; i < b.length; i++) {

			arr[n1 + i] = b[i];

		}
		
		for (int i : arr) {
			
			System.out.println(i);
			
		}

	}

}
