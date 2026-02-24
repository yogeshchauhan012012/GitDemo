package practicescoding;

public class Rightpascaltriangle {

	public static void main(String[] args) {
	
		int i,j,k;
		int num=4;
		
		for(i=1;i<=num;i++)
		{
		for(k=i;k>=i;k--)
		{
			System.out.print(" ");
		}
		  for(j=i;j>=i;j--)
		  {
			  System.out.print("*");
		  }
		  System.out.println();
		}
	 

	}

}
