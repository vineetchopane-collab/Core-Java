package Polymorphism;

public class Relatioship {
	
	public static void main(String[] args)
	{
		Son s = new Son();
		System.out.println(s.Name);
		
		Father F = s;
		System.out.println(F.Name);
	}

}
