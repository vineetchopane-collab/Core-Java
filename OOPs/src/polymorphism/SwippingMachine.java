package Polymorphism;

public class SwippingMachine extends Card{
	
	public static void SwipeCard(Card card)     // Generalized Container  parent class reference that can accept both CreditCard and DeitCard Objects
	{
		card.Payement();                       // Payement() of Card class [Parent class Method]
	}

}

// card The reference variable can hold the child Object because DebitCards extends Card
