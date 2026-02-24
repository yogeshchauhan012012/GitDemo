package practicescoding;

import java.util.Scanner;

public class Checkvowel {

	public static void main(String[] args) {
		
		//aeiou
		Scanner vowel = new Scanner(System.in);
		System.out.print("Enter the string:");
		String input= vowel.nextLine();
		 
		if(input.toLowerCase().matches(".*[aeiou].*"))
		{
			System.out.println("yes");
		}
		else {
			System.out.println("no");
		}
	//	System.out.println(input.toLowerCase().matches(""));

	}

}
