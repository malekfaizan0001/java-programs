package javatest;
import java.util.Scanner;


public class patrrenjava2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter number ");
		int num=scan.nextInt();
		
		for(int i=1;i<=num;i++)
		{
		
			for(int j=0;j<i;j++)
			{
				System.out.print(i+" ");
			}
			System.out.println();
		}


	}

}
