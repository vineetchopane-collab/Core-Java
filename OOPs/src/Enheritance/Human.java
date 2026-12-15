package Enheritance;

public class Human extends Animal{

	{
		System.out.println("Human NS Members loading");
	}
	
	Human()
	{
		super();
		System.out.println("Human() COnstructor");
	}
	
	Human(boolean b)
	{
		System.out.println("Human(boolean) Constructor");
	}
	
	Human(int i)
	{
		super();
		System.out.println("Human(int) Constructor");
	}
	
	public static void main(String[] args)
	{
//		Human human = new Human(34);
//		Ranbir ranbir = new Ranbir();
	}
}


