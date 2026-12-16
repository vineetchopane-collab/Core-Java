package Abstraction;

public class SmsNotification implements Notification {

	@Override
	public void SendNotification()
	{
		System.out.println("Sending SMS");
	}
	
}
