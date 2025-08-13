package number.logic.question;

public class NumberOddCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num=15769,count=0;
		int num1=num;
		if(num1==0)
		{
			System.out.println("odd Digit Count: ");
			return;
		}
		do
		{
			int digit=num1%10;
			if(digit%2!=0)
			{
				 count++;	
			}
//				
		       	 num1=num1/10;
		}
		while(num1>0);
		System.out.println("Odd Number Count is: "+count);
	}

}
