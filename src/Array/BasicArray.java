package Array;

public class BasicArray {

	public static void main(String[] args) {

		int[] array = { 12, 56, 4, 3, 6, 7 };

//		for (int i = 0; i < array.length; i++) {     //traverse
//
//			System.out.println(array[i]);
//
//		}

//		for (int i = array.length-1 ; i >= 0; i--) { //revrse
// 
//			System.out.println(array[i]);
//		}

		int temp = 0;

		for (int i = 0; i <= array.length - 1; i++) {

			for (int j = i + 1; j <= array.length - 1; j++) {

				if (array[i] < array[j]) {   //ascending order

					temp = array[i];
					array[i] = array[j]; //swappng
					array[j] = temp;  

				}

			}

		}
		System.out.println(array[1]);  //second largest

	}

}
