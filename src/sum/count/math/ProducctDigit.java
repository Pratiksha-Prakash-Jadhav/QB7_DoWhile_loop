package sum.count.math;

public class ProducctDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int product = 1,number=55;
//        int tempNumber = number; 

        while (number > 0) {
            int digit = number % 10;
            product =product* digit;            
            number /= 10;            
        }
        System.out.println("The product of digits 45 is: " + product);
	}

}
