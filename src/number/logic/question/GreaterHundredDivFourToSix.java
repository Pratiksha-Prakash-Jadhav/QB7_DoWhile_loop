package number.logic.question;

import java.util.Scanner;

public class GreaterHundredDivFourToSix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number greater than 100: ");
		int num=sc.nextInt();
		do
		{
			if(num%4==0 && num%6==0)
			{
			System.out.println("given Number Divisible 4 and 6: "+num);
			}
			else
			{
				System.out.println("given Number not  Divisible 4 and 6: "+num);	
			}
			break;
			
		}while(num>=100);
		
	}

}
