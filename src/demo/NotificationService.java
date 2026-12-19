package demo;

public abstract class NotificationService {

	private String  senderName;
	private int dailyQuota;
	private int sentCount;
	public NotificationService(String senderName, int dailyQuota) {
		
		this.senderName = senderName;
		this.dailyQuota = dailyQuota;
		
	}
	protected  boolean checkQuota() {
		if(sentCount<dailyQuota) {
			sentCount++;
			return true;
		}
		return false;
	}
	 abstract boolean send(String recipient,String message);
	
	
	public String getSenderName() {
		return senderName;
	}
	
	public void setSenderName(String senderName) {
		this.senderName = senderName;
	}
	public int getDailyQuota() {
		return dailyQuota;
	}
	public void setDailyQuota(int dailyQuota) {
		this.dailyQuota = dailyQuota;
	}
	public int getSentCount() {
		return sentCount;
	}
	public void setSentCount(int sentCount) {
		this.sentCount = sentCount;
	}
	
	
}
