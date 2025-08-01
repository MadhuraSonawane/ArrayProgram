package Array;

public class ArrayPrctice {

	static int y = 43; // instance var

	int r; // instance var may or may not have a value

	ArrayPrctice() {

		r = 9;
		System.out.println(r);  // first will run the constructor

	}

	public static void main(String[] args) {

		ArrayPrctice arr = new ArrayPrctice();
		System.out.println(arr.y);

		int x = 10; // local var

		System.out.println(x);
	}

}
