package javatest;

import java.util.Scanner;

public class menudrivenswitchshort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner Scan = new Scanner(System.in);
		
		 System.out.println("1. Addition");
			System.out.println("2. Substraction");
			System.out.println("3. Mulplication");
			System.out.println("4. Division");
			System.out.println("5. Exit");
			System.out.println("Please enter 2 numbers ");
			int num1 = Scan.nextInt();
			int num2 = Scan.nextInt();
			System.out.println("Please enter your choice :");
			
			int choice = Scan.nextInt();
			switch(choice) {
			case 1:
				//System.out.println("Please enter 2 numbers ");
				//int num1 = Scan.nextInt();
				//int num2 = Scan.nextInt();
				System.out.println("Addition of 2 numbers is " + (num1 + num2));
				break;
			case 2: 
				//System.out.println("Please enter 2 numbers ");
				//int num3 = Scan.nextInt();
				//int num4 = Scan.nextInt();
				System.out.println("Substraction of 2 numbers is " + (num1 - num2));
				break;
			case 3:
				//System.out.println("Please enter 2 numbers ");
				//int num5=Scan.nextInt();
				//int num6=Scan.nextInt();
				System.out.println("Multiplication  of 2 numbers is "+(num1*num2));
				break;
			case 4:
				//System.out.println("Please enter 2 numbers ");
				//int num7=Scan.nextInt();
				//int num8=Scan.nextInt();
				System.out.println("Division of 2 numbers is "+(num1/num2));
				break;
			case 5: 
				System.out.println("OK Bye ");
				break;
			
		default:
			
				System.out.println("Please enter valid choice ");
			
			
			}



	}

}
