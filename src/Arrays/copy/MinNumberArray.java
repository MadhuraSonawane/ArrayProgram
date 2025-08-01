package Arrays.copy;

public class MinNumberArray {

	public static void main(String[] args) {
		
		  int arr []= {34,67,2,56,44,77};
		  
		     int min = arr[0];
		     
		     for(int i =0; i < arr.length; i++) {
		    	 for (int j =1; j < arr.length; j++) {
		    		 
		    		 if (arr[0] > arr[j]) {
		    			 
		    			 arr[0] = arr[j];
		    			 
		    		 }
		    	 }
		     }
		     System.out.println(arr[0]);
		  
		  }
}

	


