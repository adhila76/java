package array_programs;

import java.util.Scanner;

public class array_ascending {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.println("enter the array limit ");
int n=sc.nextInt();
int[] arr=new int[n];
int temp=0,j=0,i;
System.out.println("enter the array ");
for (i=0;i<arr.length;i++)
{
	arr[i]=sc.nextInt();
}
for(i=0;i<arr.length-1;i++)
{
	for(j=i+1;j<arr.length;j++)
	{
		if(arr[i]>arr[j])
		{
			temp=arr[i];
			arr[i]=arr[j];
			arr[j]=temp;
		}
	}
}
System.out.println("ascending order is ");
for(i=0;i<arr.length;i++)
{
	System.out.println(" "+arr[i]);
	}
}

}
