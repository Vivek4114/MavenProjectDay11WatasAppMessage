package com.nit.sbean;

import org.springframework.stereotype.Component;

@Component("watsappNotification")
public class WhatsAppNotification implements NotificationStrategy {

	@Override
	public void send(String message) {
		System.out.println("[Watsapp]"+message + " Received message On the Watsapp");
	}

}
