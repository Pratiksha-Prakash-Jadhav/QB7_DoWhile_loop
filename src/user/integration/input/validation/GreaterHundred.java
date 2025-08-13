package user.integration.input.validation;

import java.util.Scanner;

public class GreaterHundred {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num;
		Scanner sc=new Scanner(System.in);
		do
		{
			System.out.println("Enter a Number: ");
			 num=sc.nextInt();
	
		}while(num<=100);
		System.out.println("Grater than 100 is: "+num);
	}

}
