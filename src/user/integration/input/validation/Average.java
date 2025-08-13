package user.integration.input.validation;

import java.util.Scanner;

public class Average {

	static public  void  main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter math subject mark: ");
		float math=sc.nextFloat();
		
		System.out.println("Enter english subject mark: ");
		float english=sc.nextFloat();
		
		System.out.println("Enter marathi subject mark: ");
		float marathi=sc.nextFloat();
		
		System.out.println("Enter hindi subject mark: ");
		float hindi=sc.nextFloat();
		
		System.out.println("Enter biology subject mark: ");
		float biology=sc.nextFloat();
		
		float marks=math+english+marathi+hindi+biology;
		System.out.println(marks);
		
		float num,avg=0;
		do
		{
			 
			 if(math==-1 || english==-1 || marathi==-1 || hindi==-1 || biology==-1)
			 {
				 avg=marks/5;
			 }
			
		}while(marks!=-1);
		System.out.println("Avreage of 5 subject: "+avg);
	}

}
