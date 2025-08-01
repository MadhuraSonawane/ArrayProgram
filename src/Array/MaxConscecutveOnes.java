package Array;


//we need to find out the maximun count conscecutive 1.s 
public class MaxConscecutveOnes {

	public static void main(String[] args) {

		int arr[] = { 1, 1, 0, 1, 1, 1 ,1};

		int count = 0;

		int MaxCount = 0;

		for (int i = 0; i < arr.length; i++) {

			if (arr[i] == 1) {

				count++;

				MaxCount = Math.max(MaxCount, count);

			} else {

				count = 0;

			}

		}

		System.out.println(MaxCount);

	}
}
