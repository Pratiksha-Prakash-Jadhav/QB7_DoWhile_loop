package sum.count.math;

import java.util.Scanner;

public class Max_MinDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int max = -1,number=193;
        int tempNumber = Math.abs(number); 
        
        if(tempNumber==0)
        {
        	max=0;
        }
        else {
        do {
            int digit = tempNumber % 10;
            if(digit>max)     
            {
            	max=digit;
            }
            tempNumber=tempNumber/10;
        }while (tempNumber > 0);
     }
        System.out.println("Given number is: "+number);
        System.out.println("The Maximun of digits  is: " + max);
        System.out.println("======================");
      
        int min=9,num=437;
        int tempnum=num;
       
        if(tempnum==0)
        {
        	min=0;
        }
        else
        {
        	do
        	{
        		int digit=tempnum%10;
        		  if(digit<min)
        		  {
        			  min=digit;
        		  }
        		  tempnum=tempnum/10;
        	}while(tempnum>0);
        }
        System.out.println("Original Number: "+num);
        System.out.println("The Minimum of Digit is: "+min );
	}

}
