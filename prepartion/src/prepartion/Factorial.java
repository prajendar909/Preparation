package prepartion;
import java.util.*;
public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
     long n=sc.nextInt();
     long fact=1;
     for(long i=n;i>=1;i--) {
    	 fact=i*fact;
    	 System.out.print(i+"*");
     }
    
     System.out.println("="+fact);
	}

}
