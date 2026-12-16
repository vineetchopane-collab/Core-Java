package convertingType;
public class UnBoxing {

	public static void main(String[] args)
	{
		Integer a = new Integer(10);
		int i = a.intValue();
		System.out.println(i);
		
		Boolean b = new Boolean(false);
		boolean j = b.booleanValue();
		System.out.println(j);
	}
}
