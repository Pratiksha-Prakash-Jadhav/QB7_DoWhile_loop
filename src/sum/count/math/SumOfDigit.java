package sum.count.math;

public class SumOfDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a=1,sum=0,s,num=123;
		do
		{
			s=num%10;
			sum=sum+s;
			num=num/10;
		}while(a<=num);
		System.out.println("Sum of digit: "+sum);
	}

}
