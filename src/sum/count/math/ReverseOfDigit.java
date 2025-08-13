package sum.count.math;

public class ReverseOfDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a=1,num=456,rev=0,r;
		int num1=num;
		do
		{
			r=num%10;
			rev=rev*10+r;
			num=num/10;
			System.out.println(num1+" Reverse Of :"+rev);
		}while(a<=num);
	
	}

}
