package Polymorphism;

public class SwipeCard {

	public static void main(String[] args)
	{
//		System.out.println(SwippingMachine.SwipeCard(new CreditCard));
		
		SwippingMachine.SwipeCard(new DebitCard());
		SwippingMachine.SwipeCard(new CreditCard());
	}
}
