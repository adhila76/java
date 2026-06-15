package array_programs;

import java.util.Scanner;

public class array_duplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int i,j,count=0;
Scanner sc=new Scanner(System.in);
System.out.println("enter array limit ");
int n=sc.nextInt();
System.out.println("enter the array ");
int arr[]=new int[n];
for(i=0;i<arr.length;i++)
{
	arr[i]=sc.nextInt();
}
System.out.println("entered array elements are ");
for(i=0;i<arr.length;i++)
{
	System.out.println(" "+arr[i]);
}
System.out.println("the duplicates entries are ");
for(i=0;i<=arr.length-1;i++)
{
	for(j=i+1;j<=arr.length-1;j++)
	{
		if (arr[i]==arr[j])
		{
			System.out.println("    "+arr[i]);
		}
	}
}
	}

}
