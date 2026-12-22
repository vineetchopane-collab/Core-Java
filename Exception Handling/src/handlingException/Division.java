package handlingException;

public class Division {
	
	public static void main(String[] args)
	{
		System.out.println("Main Started");
		
		division(10,0);
	}

	
	public static void division(int num, int deno)
	{
		System.out.println("Division Started");
		
		System.out.println(div(num,deno));
		System.out.println("Division ended");
	}
	
	
	public static int div(int a, int b)
	{
		return a/b;
	}
}
