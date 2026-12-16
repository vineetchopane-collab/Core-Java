package Abstraction;

public interface Notification {
	
	void SendNotification();
	
	default void NotificationStatus()
	{
		System.out.println("Sending Notification");
	}

}
