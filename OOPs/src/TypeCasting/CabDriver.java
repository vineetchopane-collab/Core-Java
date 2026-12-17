package TypeCasting;
import java.util.*;
public class CabDriver {
	
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("---------------Welcome to Ola Cabs----------------");
		System.out.println();
		System.out.println("1.Mini");
		System.out.println("2.Sedan");
		System.out.println("3.Sedan");
		System.out.println("4.Luxury");
		System.out.println("Choose an option");
		
		int Option = sc.nextInt();
		System.out.println(Option);
		
		Cab cab = null;       // Generalized Container
		
		switch(Option)
		{
		
		case 1:{
	 		       cab = new Mini();
			       System.out.println("Mini is selected");
		       }break;
		       
		case 2:{
			       cab = new Sedan();
			       System.out.println("Sedan is selected");
		       }break;
		
		case 3:{
		           cab = new SUV();
		           System.out.println("SUV is selected");
	           }break;
		
		case 4:{
		           cab = new Luxury();
		           System.out.println("Luxury is selected");
		       }break;
		       
		       default:{
		    	          System.err.println("Invalid Option");
		       }
	
		}
       
		 sc.close();
	}
       
}
