package javatest;
import java.util.Scanner;
public class cheaksignal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner obj=new Scanner(System.in);
		System.out.println("enter color");
		String color=obj.nextLine();
		if(color.equals("red"))
			System.out.println("stop");
		else if(color.equals("yellow"))
			System.out.println("go slow");
		else if(color.equals("green"))
			System.out.println("go now");
			else
				System.out.println("enter wrong number");

	}

}
