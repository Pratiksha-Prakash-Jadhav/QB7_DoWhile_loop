package user.integration.input.validation;

import java.util.Scanner;

public class PositiveNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		int num;
		
		do
		{
			System.out.println("enter a positive number: ");
			 num=sc.nextInt();
			
		}
		while(num<=0);
		System.out.println("positive number: "+num);
	}

}
