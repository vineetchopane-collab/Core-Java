package handlingException;
import java.util.*;
public class MathsException {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Main Started");
		System.out.println();
		
		System.out.println("Select an option: ");
		System.out.println("1. Division");
		System.out.println("2. Extracting a character from string");
		
		System.out.println("Enter the choice: ");
		
		try
		{
			int choice = sc.nextInt();
			
			switch(choice)
			{
			case 1:{
				        System.out.println("Enter Numerator");
				        int num = sc.nextInt();
				        
				        System.out.println("Enter Denominator");
				        int deno = sc.nextInt();
				        
				        System.out.println("Division: " + num/deno);
				        
			        } break;
			
			case 2:{
				         String s = "Infosys";
				         System.out.println("Enter index of character which has to be extracted from " + s);
				         
				         int index = sc.nextInt();
				         System.out.println("Extracted character from: " + s.charAt(index));
				         
			        }break;
			}
     	}
		
		catch(Exception e)
		{
			System.out.println("Exception handled");
		}
		
		System.out.println("main() ended");
	}
}
