package Arrays.copy;

public class ArrayInMethod {

	public static int[] ReverseArray(int[] array) {

		int rev[] = new int[array.length];

		int j=0;
		for (int i = array.length-1; i >= 0; i--) {
			
			rev[j] = array[i];
			j++;

			
		}
		return rev;

	}

	public static void main(String[] args) {

		int x[] = { 45, 67, 89, 65, 43 };

		int[] res = ArrayInMethod.ReverseArray(x);

		System.out.println("rever element");

		for (int i = 0; i < res.length; i++) {
			System.out.println(res[i]);

		}

	}

}
