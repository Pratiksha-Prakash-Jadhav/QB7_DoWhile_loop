package user.integration.input.validation;

import java.util.Scanner;

public class EvenNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		int num;
		do
		{
			System.out.println("Enter your Number: ");
			num=sc.nextInt();
			
			if(num%2==0)
			{
				System.out.println("It is Even Number: ");
				break;
			}
		}while(num!=0);
		System.out.println("Even Number: "+num);
	}

}
