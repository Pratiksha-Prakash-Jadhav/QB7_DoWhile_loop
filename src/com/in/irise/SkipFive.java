package com.in.irise;

import java.util.Scanner;

public class SkipFive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your Number: ");
		int num=sc.nextInt();
		
		int a=1;
		do
		{
			if(a==5)
			{
				a++;
				continue;
			}
			System.out.println(a);
			a++;
		}
		while(a<=num);
	}

}
