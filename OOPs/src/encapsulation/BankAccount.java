package encapsulation;
public class BankAccount {

	// Properties 
	
	long AccountNo;
	String BankName;
	private double Balance;
	private int Pin;
	
	// Parameterized constructor 
	
	public BankAccount(long AccountNo, String BankName, double Balance, int Pin)
	{
		this.AccountNo = AccountNo;
		this.BankName = BankName;
		this.Balance = Balance;
		this.Pin = Pin;
	}
	
	// Getter Methods

	public long getAccountNo() {
	    return AccountNo;
	}

	public String getBankName() {
	    return BankName;
	}
	
	// Check Balance Method
	
	public void CheckBalance(int Pin)
	{
		if(this.Pin == Pin)
		{
			System.out.println("Balance: " + Balance);
		}
		
		else
		{
			System.out.println("Pin is incorrect");
		}
	}
	
	// WithDrawl Method 
	
	public void WithDrawl(double WithDrawlAmount, int Pin)
	{
		if(this.Pin == Pin)
		{
			if(WithDrawlAmount > Balance || WithDrawlAmount < 0)
			{
				System.out.println("Please check the amount");
			}
			
			else
			{
				Balance -= WithDrawlAmount;
				System.out.println("Done Successfully");
				System.out.println("Withdrawl Amount: " + WithDrawlAmount);
				System.out.println("Remaining Balance: " + Balance);
			}
		}
		
		else
		{
			System.out.println("Pin is incorrect");
			System.out.println("Cant Performr WithDrawl");
		}
	}
	
	// Deposit Method
	
	public void Deposit(double depositAmount)
	{
		if(depositAmount > 0)
		{
			Balance += depositAmount;
			System.out.println("Depositted Successfully");
			System.out.println("Balance: " + Balance);
		}
		
		else
		{
			System.err.println("Please check the amount you entered");
			System.out.println("Can't perform Deposit");
		}
	}
	
	// Setter Method 
	
	public void setAccountNo(long AccountNo)
	{
		this.AccountNo = AccountNo;
	}
	
	public void setBankName(String BankName)
	{
		this.BankName = BankName;
	}
}
