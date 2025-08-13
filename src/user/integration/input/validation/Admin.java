package user.integration.input.validation;

import java.util.Scanner;

public class Admin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		String s;
		do
		{
			System.out.println("Enter a string: ");
			 s=sc.nextLine();
		}
		while(!s.equalsIgnoreCase("admin"));
		System.out.println("Your String is: "+s);
	}

}
