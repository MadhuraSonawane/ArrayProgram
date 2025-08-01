package Arrays.copy;

public class ArrayString {

	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 4, 5 };
		
		int first = arr[0];
		
		int last = arr.length;
		
	 System.out.println(last);
	 System.out.println(first);

		int sum = 0;
		for (int i = 0; i < arr.length; i += 2) {

			sum = sum + arr[i];

			System.out.println(+arr[i]);
		}

		System.out.println(sum);
	}

}
