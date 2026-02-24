package practicescoding;

public class Swaptwonumberwithoutthirdvariable {

	public static void main(String[] args) {
		
		int i=5;
		int j=6;
		 System.out.println("value of 'i' :"+i);
		 System.out.println("value of 'j' :"+j);
          j=j+i;  
          i=j-i;  
          j=j-i;
          
          System.out.println("value of 'i' after swap:"+i);
          System.out.println("value of 'j' after swap:"+j);
   
	}

}
