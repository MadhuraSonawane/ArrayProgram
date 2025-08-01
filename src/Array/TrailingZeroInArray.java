package Array;

public class TrailingZeroInArray {

	public static void main(String[] args) {

		int arr[] = { 0, 98, 0, 78, 78, 34,  0 };
		
		int n = arr.length;

		int newArr[] = new int[n];

		int index = n - 1;

		for (int i=n-1; i > 0;i--) {

			if (arr[i] != 0) {

				newArr[i] = arr[i];
				
				index--;

			}
			

		}
		
		for (int i = 0; i < newArr.length; i++) {
			
			System.out.print(newArr[i] +" ");
			
		}

	}

}
