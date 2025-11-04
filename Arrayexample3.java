package javatest;

import java.util.Scanner;

public class Arrayexample3 {

	public static void main(String[] args) {
		// TODO Auto-generated method 
		Scanner scan=new Scanner(System.in);
		int []num=new int[5];
		for(int i=0;i<num.length;i++)
		{
			System.out.print("Enter element ");
			
			num[i]=scan.nextInt();
		}
		for(int i=0;i<num.length;i++)
		{
			System.out.println(num[i]);
		}


	}

}
