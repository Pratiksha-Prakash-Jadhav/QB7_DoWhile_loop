package sum.count.math;

public class CountNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a=123,count=0;
		System.out.println("Given Number: "+a);
		
		do
		{
			a=a/10;
			count++;
		}while(a!=0);
		System.out.println("Given number Digit Count is: "+count);
	}

}
