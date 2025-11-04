package javatest;

public class Arrayexample2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num[]=new int[20];

		num[0]=100;
		num[1]=200;
		num[2]=450;
		num[7]=390;
		num[16]=500;
		for(int i=0;i<num.length;i++)
		{
			System.out.println(num[i]);
		}
		
		System.out.println(num[7]);

	}

}

