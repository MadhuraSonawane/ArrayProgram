package Array;

public class missinEleArray {

	public static void main(String[] args) {
		
			int arr[]= {1,2,3,5};
			
			int N=5; 
			int sum=0;
			
			for (int i = 0; i < N-1; i++) {
				sum += arr[i];         //arraysum 
			}
			
			int s= (N *(N+1))/2;   //
			
			System.out.println("missing num" +(sum-s));
			
	}

}
