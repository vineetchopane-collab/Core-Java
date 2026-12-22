package UsingThrowKeyword;

public class CheckEligibilityForVoting {
	
	public static void main(String[] args)
	{
		
//		CheckEligibilityForVote(23);
		CheckEligibilityForVote(17);                         // Throw keyword is use to generate exception explicitly from the programmer
	}
	
	public static void CheckEligibilityForVote(int age)
	{
		if(age >= 18)
		{
			System.out.println("Eligible for Voting");
		}
		
		else {
			     throw new ArithmeticException("Age: " + age +" is less then 18, we can't vote");
		}
	}
}
