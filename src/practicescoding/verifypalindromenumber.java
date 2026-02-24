package practicescoding;

import java.util.Scanner;

public class verifypalindromenumber {

	public static void main (String arg[])
	{
		Scanner number= new Scanner(System.in);
		System.out.println("Enter the number:-");
		int value=number.nextInt();
		int n=value;
		int revers=0;
		while(n>0)
		{
		revers= revers*10+n%10;
		n=n/10;
		}
		
		System.out.println("Output:-"+revers);
		if(value==revers) {
			System.out.println("Yes it is Palindrome  number");
		}
		
		else
		
			System.out.println("No it is not Palindrome  number");
		
		
	}
}
