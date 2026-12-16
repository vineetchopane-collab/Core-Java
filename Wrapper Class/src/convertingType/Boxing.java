package convertingType;
public class Boxing {

	public static void main(String[] args)
	{
		int a = 10;
		Integer i = Integer.valueOf(a);        // Boxing 
		System.out.println(i);
		
		char c = '$';
		Character j = Character.valueOf(c);
		System.out.println(j);
		
		Double d = Double.valueOf(23.897);
		System.out.println(d);
		
		System.out.println(i.getClass().getName());
		
		
	}
}
