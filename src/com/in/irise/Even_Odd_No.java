package com.in.irise;

public class Even_Odd_No {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a=1;
		System.out.println(" Even Number 1 to 50: ");
		do
		{
			if(a%2==0)
				System.out.println(a);
			a++;
		}
		while(a<=50);
		
		System.out.println("==============");
		int b=1;
		System.out.println("Odd Number 1 to 50: ");
		do
		{
			if(b%2!=0)
				System.out.println(b);
			     b++;
		}
		while(b<=50);
	}

}
