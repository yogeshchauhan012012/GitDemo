package practicescoding;

public class Trianglepattern {

	public static void main(String[] args) {
		
		starpattern();
		numberpattern();
		palindromepattern(); 
		
	}
	
	public static void starpattern()
	{
		int i,j,k;
		int num=4;
		for(i=1;i<=num;i++)
		{
	   for(k=num;k>=i;k--)
	   {
		   System.out.print(" ");
	   }
		 for(j=1;j<=i;j++)
		 {
			 System.out.print("* ");
		 }
		 System.out.println();
		}
	}

	
	public static void numberpattern()
	{
		
		int i,j,k;
		int num=4;
		for(i=1;i<=num;i++)
		{
			for(j=num;j>=i;j--)
			{
				System.out.print(" ");
			}
			for(k=1;k<=i;k++)
			{
				System.out.print(i+" ");
			}
			System.out.println();
		}
	}

	public static void palindromepattern()
	{
		
		int i,j,k;
		int num=4;
		for(i=1;i<=num;i++)
		{
			for(j=num;j>=i;j--)
			{
				System.out.print(" ");
			}
			for(k=1;k<=i;k++)
			{
				System.out.print(k+" ");
			}
			System.out.println();
		}
	}
}
