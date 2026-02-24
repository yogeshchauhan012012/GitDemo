package practicescoding;

public class Righthalfpyramid {

public static void main (String[]arg)
{
	
	starpattern();
	numberincreasepattern();
	numberchangepattern();
	
}
public static void starpattern()
{
  int i,j; 
	int num=4;
	
	for(i=1;i<=num;i++)
	{
		for(j=1;j<=i;j++)
		{
			System.out.print("*");
		}
		System.out.println();
	}
	
}


public static void numberincreasepattern()
{
	int i,j;
	int num=4;
	for(i=1;i<=num;i++)
	{
		for(j=1;j<=i;j++)
		{
			System.out.print(j);
		}
		System.out.println();
	}
}

public static void numberchangepattern()
{
	int i,j;
	int num=4;
	int n=1;
	for(i=1;i<=num;i++)
	{
		for(j=1;j<=i;j++)
		{
			System.out.print(n+" ");
			n++;
		}
		System.out.println();
	}
}
}
