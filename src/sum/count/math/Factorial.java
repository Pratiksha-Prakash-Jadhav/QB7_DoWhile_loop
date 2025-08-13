package sum.count.math;

public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a=1,fact=1,num=5;
		do
		{
			fact=fact*a;
			a++;
		}
		while(a<=num);
		System.out.println("Factirial of 5 is: "+fact);
	}

}
