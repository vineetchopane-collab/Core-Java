package Polymorphism;

public class MethodShadowing {
	
	public static void main(String[] args)
	{
		Child c = new Child();
		c.test();
		
		Parent P = c;
		P.test();
	}

}
