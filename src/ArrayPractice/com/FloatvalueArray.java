
//sum of all elements in array
package ArrayPractice.com;

public class FloatvalueArray {

	public static void main(String[] args) {
		
		float marks[]= {23.5f,67.5f,44.6f,44.5f,100f};
		
		float sum=0;
		
		for(int i=0;i<=marks.length-1;i++) {
			
			sum=sum+marks[i];
			
		}
	     System.out.println("the sum of elements is "+sum);
		
	}

}
