package practicescoding;

import java.util.Arrays;
import java.util.Scanner;

public class Reversestring {

	public static void main(String[] args) {
		
		
		Scanner value = new Scanner(System.in);
		System.out.println("Enter the String value");
		String input= value.nextLine();
		 char[]arr= input.toCharArray();
		 
		 for(int i=arr.length-1;i>=0;i--)
		 {
			 System.out.print(arr[i]);
		 }
		 
		
		

	}

}
