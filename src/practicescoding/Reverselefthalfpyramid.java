package practicescoding;

public class Reverselefthalfpyramid {

	public static void main(String[] args) {
		
		starpattern();
		numberpattern();
		increasechangepattern();
	}
		
	public static void starpattern ()
	{
		int i,j,k;
		int num=4;
		for(i=1;i<=num;i++)
		{
			for(j=1;j<=i;j++)
			{
				System.out.print(" ");
			}
			for(k=num;k>=i;k--)
			{
				System.out.print("*");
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
			for(j=1;j<=i;j++)
			{
			System.out.print(" ");
			}
			
		for (k=num;k>=i;k--)
		{
			System.out.print(k);
			
		}
		System.out.println();
	}
	}
	
	public static void increasechangepattern()
	{
		int i,j,k;
		int num=4;
		int n=10;
		for(i=1;i<=num;i++)
		{
			for(j=1;j<=i;j++)
			{
				System.out.print(" ");
			}
			for(k=num;k>=i;k--)
			{
				System.out.print(" "+n);
				n--;
			}
			System.out.println();
		}
		
	}
		
}
