package com.in.irise;

import java.util.Scanner;

public class ReverseN0 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Your Number: ");
		int num=sc.nextInt();
		
		int a=1;
		do
		{
			System.out.println(num);
			num--;
		}
		while(a<=num);
	}

}
