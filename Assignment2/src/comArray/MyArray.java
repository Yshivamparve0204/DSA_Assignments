package comArray;

import java.util.Arrays;
import java.util.Scanner;

public class MyArray {

	private int arr[];
	private int top;
	public MyArray()
	{
		arr=new int[20];
		top=-1;
		
	}
	public MyArray(int size)
	{
		arr=new int[size];
		top=-1;
	}
	public boolean isFull()
	{
		return top==arr.length-1;
	}
	public boolean isEmpty()
	{
		return top==-1;
	}
	public void push(int num)
	{
		if(!isFull())
		{
			top++;
			 arr[top]=num;
			 System.out.println("pushed"+num);
		}
		else {
			System.out.println("stack is full");
		}
	}
	public int pop()
	{
		if(!isEmpty())
		{
			int num=arr[top];
			top--;
			System.out.println("deleted"+num);
			return num;
		}
		else {
			System.out.println("stack is empty");
		}
		return -1;
	}
	
	public static void acceptString()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the string:");
		 String n=sc.next();
		char a=0;
		String s="";
		String str[]=new String[n.length()];
			 System.out.println("reverse string is:");
			  for(int j=str.length-1;j>=0;j--) {
			  a=n.charAt(j);
			  System.out.print(a);
			  s=s+a;
			  }
			  System.out.println();
			
			  
			 if(n.equals(s))
		 {
				 System.out.println("palindrom string "+s);
				 
			 }
			 else {
				 System.out.println("not palindrome string:: "+s);
			 }
			 
			  
			  
		
	}
	
}
