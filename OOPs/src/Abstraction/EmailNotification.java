package Abstraction;

public class EmailNotification implements Notification{
	
	@Override
	public void SendNotification()
	{
		System.out.println("Sending Email");
	}

}
