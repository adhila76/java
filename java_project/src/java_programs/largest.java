package java_programs;

import java.util.Scanner;

public class largest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.println("enter the numbers :");
{
	int n=sc.nextInt();
	int i=sc.nextInt();
	int j=sc.nextInt();
	if(n>i&&n>j)
	{
		System.out.println("the largest number is "+n);
	}
	else if(i>j)
	{
		System.out.println("the largest number is "+i);
	}
	else 
	{
		System.out.println("the largest number is "+j);
	}
}
	}

}
