package Arrays.copy;

public class CopyArray {

	public static void main(String[] args) {

		int x[] = { 12, 13, 14, 8 };

		int y[] = new int[4];

		for (int i = 0; i < x.length; i++) {

			y[i] = x[i];

		}

		for (int i = 0; i < y.length; i++) {

			System.out.println(y[i]);

		}

	}

}
