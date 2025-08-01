//find out number present in array or not
package Array;

public class ElementPresentOrNot {
	
	public static void main(String[] args) {
		
	
	int array[] = {2,5,35,4,57,5};
	
	int num =35;
	
		boolean isInArray = false;
		
		for(int i=0;i<=array.length-1;i++) {
			
			if(num == array[i]) {
				
				isInArray =true;
				
				break;	
			}	
			}
		
		if(isInArray ==true){
			
			System.out.println("this element is present in array");
				
		}else {
			System.out.println("this element is not present in array");
		
		}
			
	}

}
