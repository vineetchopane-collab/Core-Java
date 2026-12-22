package CheckedCustomException;

public class EmployeeRegistration {

	public static void main(String[] args)
	{
		try
		{
			Employee el = new Employee("Vineet",18);
		}
		
		catch(InvalidAgeException e)
		{
			e.printStackTrace();
		}
		
		System.out.println("Main() ended");
	}
}
