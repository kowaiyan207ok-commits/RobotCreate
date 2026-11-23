package demo;

public class SMSService extends NotificationService implements Auditable {

	public SMSService(String senderName, int dailyQuota) {
		super(senderName, dailyQuota);
		
	}

	@Override
	public void logActivity(String logMessage) {
		System.out.println("[SMS AUDIT]:"+logMessage);
		
	}

	@Override
	boolean send(String recipient, String message) {
		if(checkQuota()&& message.length()<=20) {
			this.logActivity(message);
			return true;
		}
		return false;
	}

}
