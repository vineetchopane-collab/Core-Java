package Enheritance;

public class Ranbir extends Human {

	Ranbir()
	{
		super(false);
		System.out.println("Ranbir() Constructor");
	}
	
	Ranbir(double d)
	{
		super((int)d);
		System.out.println("Ranbir(double) COnstructor");
	}
	
	{
		System.out.println("Ranbir NS Members loading");
	}
}



