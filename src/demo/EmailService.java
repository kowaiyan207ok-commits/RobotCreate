package demo;

public class EmailService extends NotificationService implements Auditable{

	public EmailService(String senderName, int dailyQuota) {
		super(senderName, dailyQuota);
		
	}

	@Override
	public void logActivity(String logMessage) {
		System.out.println("[EMAIL AUDIT]:"+logMessage);
		
	}

	@Override
	 boolean send(String recipient, String message) {
		if(checkQuota()&& recipient.contains("@")) {
		this.logActivity(message);
		return true;
		}
		return false;
	}

}
