package Enheritance;
public class Son extends Father{
	
	String Name = "Vineet";
	
	public void DisplayName()
	{
		String Name = "Venkatrao";
		System.out.println(Name);        // It will access local variable 
		System.out.println(this.Name);   // This Keyword will have internal reference so it will print non static variable value 
		
		System.out.println(super.Name);  // Super Keyword is Father type is will first give access to Father class which Name variable e 
	}
	
	public static void main(String[] args)
	{
		Son s = new Son();
		s.DisplayName();
	}

}
