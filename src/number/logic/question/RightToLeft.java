package number.logic.question;

public class RightToLeft {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int rev=0,r,num=1234;
		int originalnum=num;
		do
		{
			r=num%10;
			rev=rev*10+r;
			num=num/10;
			
		}while(num!=0);
		System.out.println("Original Number: "+originalnum);
		System.out.println("Right to Left Number:"+rev);
		
		
		
	}

}
