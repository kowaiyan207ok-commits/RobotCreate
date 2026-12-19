package demo;

import java.util.Scanner;

public class TestCases {

	public static void main(String[] args) {
		NotificationService [] services=new  NotificationService[2];
		Scanner s=new Scanner(System.in);
		for(int i=0;i<services.length;i++) {
			System.out.println("enter chooice =1.Email  2.sms ");
			int num=s.nextInt();
			System.out.println("enter your name ");
			String name=s.next();
			System.out.println(" enter sent message");
			
			String sent=s.next();
			
			if(num==1) {
				services[i]=new EmailService("Admin",1);
				}else {
					services[i]=new SMSService("System",2);
				}
			boolean notificationStatus=services[i].send(name, sent);
			System.out.println("Notification Sent Status :"+notificationStatus);
		}
		

	}

}
