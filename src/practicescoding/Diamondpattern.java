package practicescoding;

public class Diamondpattern {

	public static void main(String[] args) {
		int i, j, k;
		int num = 4;
		

		for(i=1;i<num;i++)
		{
			for(j=num;j>=i;j--)
			{
				System.out.print(" ");
			}
			for(k=1;k<=i;k++)
			{
				System.out.print("* ");
			}
			System.out.println();
			}
		
		for(i=1;i<=num;i++)
		{
			for(j=1;j<=i;j++)
			{
				System.out.print(" ");
			}
			for(k=num;k>=i;k--)
			{
				System.out.print("* ");
			}
			 System.out.println();
			}

		
//	    1 
//	    2 2 
//	   3 3 3 
//	  4 4 4 4 
//	 5 5 5 5 5 
//	6 6 6 6 6 6 

		
			/*
			 * int i,j; int num = 6; for(i=1; i<=num; i++) { for (j=1; j<=num-i;j++) {
			 * System.out.print(" "); } for (j=1;j<=i;j++) { System.out.print(i+" "); }
			 * System.out.println(); }
			 */
	}
}