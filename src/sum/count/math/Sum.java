package sum.count.math;

import java.util.Scanner;

public class Sum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number: ");
		int num=sc.nextInt();
		
		int a=1,sum=0;
		do
		{
			sum=sum+a;
			++a;
		}
		
		while(a<=num);
		System.out.println("Sum Of All 1 to n: "+sum);
		
		int b=1,sum1=0;
		do
		{
			if(b%2==0)
				sum1=sum1+b;
			++b;
		}
		while(b<=num);
		System.out.println("Sum Of all Even number: "+sum1);
		
		int c=1,sum2=0;
		do
		{
			if(c%2!=0)
				sum2=sum2+c;
			++c;
		}
		while(c<=num);
		System.out.println("Sum of all Odd Number: "+sum2);
	}
	

}
