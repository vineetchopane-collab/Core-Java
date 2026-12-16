package Abstraction;

public class NotificationDriver {

	public static void main(String[] args)
	{
		Notification N;        // reference variable of notification
		
		N = new SmsNotification();     // upcasting ref from SMS-Notification(C) type to Notification
		N.NotificationStatus();
		N.SendNotification();
	}
}
