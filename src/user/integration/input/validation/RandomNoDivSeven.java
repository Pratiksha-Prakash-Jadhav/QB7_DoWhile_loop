package user.integration.input.validation;

import java.util.Scanner;

public class RandomNoDivSeven {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
		Scanner sc=new Scanner(System.in);
		int num;
		do
		{
			System.out.println("Enter Random Number: ");
			num=sc.nextInt();
			
			if(num%7==0)
				System.out.println("Your Number Divisible By 7 is:  "+num);
				
			
		}while(num%7!=0);
		
//		System.out.println("Your Number is: "+num);
	}

}

