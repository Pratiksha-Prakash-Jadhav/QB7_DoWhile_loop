package com.in.irise;

import java.util.Scanner;

public class SquareNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number: ");
		int num=sc.nextInt();
		
		int a=1;
		do
		{
			System.out.println(a*a);
			a++;
		}
		while(a<=num);
			
	}

}
