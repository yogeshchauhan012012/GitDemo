package practicescoding;

public class lefthalfpyramid {

	public static void main (String[]arg)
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
			  System.out.print("*");
		  }
		  System.out.println();
	  }
	}
}
