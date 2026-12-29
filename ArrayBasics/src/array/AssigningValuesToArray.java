package array;
import java.util.*;
public class AssigningValuesToArray {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the size of the array");
		int Size = sc.nextInt();
		
		String[] Heroes = new String[Size];
		
		for(int i=0; i<Heroes.length; i++)
		{
			Heroes[i] = sc.next();
		}
		
		for(int i=0; i<Heroes.length; i++)
		{
			System.out.println(Heroes[i]);
		}
	}
}
