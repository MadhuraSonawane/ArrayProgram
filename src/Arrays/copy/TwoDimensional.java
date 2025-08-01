package Arrays.copy;

public class TwoDimensional {
	
	
	//int arr[] = { 23,45,66,54,33}; //single dimensionmain
	public static void main(String[] args) {
		
	
	
	int x[][]= {{1,2,4}, {5,6,7},{8,8,9}};
	
	for (int p =0; p <=2; p++ ) {
		
		for (int c=0; c< x[p].length ;c++) {
			
			System.out.println(x[p][c]);
			
		}
	}
 
	
}
}