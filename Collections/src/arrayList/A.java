package arrayList;
import java.util.ArrayList;
public class A {

	public static void main(String[] args)
	{
		ArrayList a1 = new ArrayList();
		System.out.println(a1.isEmpty());
		
		a1.add(10);
		a1.add(20);
		a1.add(30);
		a1.add(true);
		a1.add("hello");
		
		System.out.println(a1);
		System.out.println(a1.size());
		a1.add(10);
		System.out.println(a1);
		System.out.println(a1.size());
	}
}
