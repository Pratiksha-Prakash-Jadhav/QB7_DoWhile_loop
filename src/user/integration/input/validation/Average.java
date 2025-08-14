package user.integration.input.validation;

import java.util.Scanner;

public class Average {

	public static void  main(String[] args) {
		// TODO Auto-generated method stub
		   Scanner sc = new Scanner(System.in);

	        int mark;
	        double sum = 0;
	        int count = 0;

	        do {
	            System.out.print("Enter marks (-1 to stop the program): ");
	            mark = sc.nextInt();

	            if (mark != -1) { 
	                sum += mark;
	                count++;
	            }

	        } while (mark != -1);

	        if (count > 0) {
	            double average =  sum / count;
	            System.out.println("Average marks: " + average);
	        } else {
	            System.out.println("No marks entered.");
	        }
	}
}
