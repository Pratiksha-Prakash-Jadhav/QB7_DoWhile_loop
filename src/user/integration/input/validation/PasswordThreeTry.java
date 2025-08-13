package user.integration.input.validation;

import java.util.Scanner;

public class PasswordThreeTry {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		String pass = null;
		int tries=0;
		do
		{
			System.out.println("Enter Your Password: ");
			pass=sc.next();
			tries++;
			
			if(pass.equalsIgnoreCase("admin"))
			{
				System.out.println("Login Successfully");
				break;
			}
			else
			{
				if(tries!=3)
				{
				System.out.println("Incorrect Password.Try Again");
				}
			}
		}while(tries<3);
		
		if(!pass.equalsIgnoreCase("admin"))
		{
			System.out.println("Access Deniod. You Enter 3 Times Incorreact Password:");
	   	}
		
	}

}
