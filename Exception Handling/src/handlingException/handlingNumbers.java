package handlingException;
import java.util.*;
public class handlingNumbers {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Main() Started");
		
		System.out.println("Enter num: ");
		int num = sc.nextInt();
		
		System.out.println("Enter deno: ");
		int deno = sc.nextInt();
		
		try
		{
			System.out.println(num/deno);
		}
		
		catch(ArithmeticException e)
		{
			System.out.println("Exception handled");
		}
		
		System.out.println("Main() Ended");
	}
	
}
