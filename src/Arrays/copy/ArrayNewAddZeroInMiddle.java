package Arrays.copy;

public class ArrayNewAddZeroInMiddle {

	public static void main(String[] args) {


		int oldarr[]= {12,23,56,2};
		
		int newarr[]= new int[oldarr.length*2];
		
		int j=0;
		
		for (int i = 0; i < oldarr.length; i++) {
			
			newarr[j] =oldarr[i];
			
			newarr[j+1]=0;
			
			j=j+2;
			
		}
		
		for (int i = 0; i < newarr.length; i++) {
			System.out.println(newarr[i]);
		}
		
	}

}
