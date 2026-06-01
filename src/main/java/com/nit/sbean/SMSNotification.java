package com.nit.sbean;

import org.springframework.stereotype.Component;

@Component("smsNofication")
public class SMSNotification implements NotificationStrategy {

	@Override
	public void send(String message) {
		 System.out.println("[SMS]"+message + " Received Message On Sms");

	}

}
