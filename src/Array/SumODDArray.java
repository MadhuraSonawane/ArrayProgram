package Array;

public class SumODDArray {
	
	public static void main(String[] args) {
		
		int arr[] = {5,4,25,6,7,9,1,2};
		
		int sum =0;
		for (int i = 0; i < arr.length; i++) {
			
			
			if(arr[i] % 2 ==0) {
				
				System.out.println(arr[i]);
			
				sum += arr[i];
				
			}
			
		}
		
		System.out.println(sum);
		
		
	}

}
