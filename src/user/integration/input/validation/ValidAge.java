package user.integration.input.validation;

import java.util.Scanner;

public class ValidAge {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Scanner sc=new Scanner(System.in);
       int age;
       do
       {
    	   System.out.println("Enter your age: ");
    	  age=sc.nextInt();
    	  
    	  if(age<1 || age>120)
    	  {
    		  System.out.println("Enter Valid Age between 1 to 120: ");
    	  }
    	 
    	  
       }
       while(age<1||age>120);
       System.out.println("Correct Age is: "+age);
	}

}
