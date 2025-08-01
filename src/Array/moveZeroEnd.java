package Array;

public class moveZeroEnd {

	public static void main(String[] args) {

		int arr[] = { 2, 5, 0, 0, 8, 0, 4, 6 };

		int n = arr.length;

		int index = 0; //1

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] != 0) {  //0= 

				arr[index] = arr[i]; // 0>2,1>5,
                index++;
			}
		}

		while (index < n) {  

			arr[index++] = 0;

		}

		for (int j = 0; j < arr.length; j++) {

			System.out.println(arr[j]);

		}

	}

}

