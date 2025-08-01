package Array;

import java.util.Scanner;

public class ArraySumAverg {

	public static void main(String[] args) {

       Scanner scan =new Scanner(System.in);
       
       System.out.println("pls enter the size of an elemets :");
       
       int size= scan.nextInt();
       
       System.out.println("pls enter the number of an elemets :");
       
       int[] array = new int[size];
       
       for(int i=0;i<=array.length-1;i++) {
    	   
    	     array[i]=scan.nextInt();
    	   
       }
         int sum=0;
         
          for(int i=0;i<=array.length-1;i++) {
    	   
    	  sum=sum+array[i];
       }
         System.out.println(sum +" :is the sum of numbers");
    	  
    	 System.out.println(sum/size +": is the avg of sum");
    	  
      }
      
	}


