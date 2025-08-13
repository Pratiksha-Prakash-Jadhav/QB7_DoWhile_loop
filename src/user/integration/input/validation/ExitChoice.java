package user.integration.input.validation;

import java.util.Scanner;

public class ExitChoice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
       int choice;
       System.out.println("Your choosing number are: ");
       System.out.println("1.Starting");
		System.out.println("2.Middle");
		System.out.println("3.Exit");
		do
		{
			
			System.out.println("Enter your choice: ");
			choice=sc.nextInt();
			
			switch(choice)
			{
			case 1:
				System.out.println("starting program");
				break;
				
			case 2:
				System.out.println("Middle program");
				break;
				
			case 3:
				System.out.println("Exit");
				break;
				
				default:
					System.out.println("Defalut value");
			}
		}while(choice!=3);
	}

}
