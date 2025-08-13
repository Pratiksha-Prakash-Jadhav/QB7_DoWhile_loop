package user.integration.input.validation;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Scanner sc=new Scanner(System.in);
		int  num;
		do
		{
			System.out.println("Enter number: ");
			num=sc.nextInt();
			
			if(!isprime(num))
			{
				System.out.println("Not a Prime Number: ");
			}
		}while(!isprime(num));
		System.out.println(" Prime Number Entered: "+num);
	}
		public static boolean isprime(int num)
		{
			if(num<=1) return false;
			for(int i=2;i<=Math.sqrt(num);i++)
			{
				if(num%i==0)
				{
					return false;
				}
			}
			return true;
		
	}

}
