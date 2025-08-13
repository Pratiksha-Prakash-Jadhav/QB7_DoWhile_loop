package number.logic.question;

public class ReverseNoCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int rev=0,r,num=2444;
		do
		{
			r=num%10;
			rev=rev*10+r;
			num=num/10;
			
		}while(num!=0);
		if(rev%2==0)
		{
			System.out.println("Reverse Number It is even: "+rev);
		}
		else
		System.out.println("Reverse Number it is odd: "+rev);
	}

}
