package com.nit.sbean;

import org.springframework.stereotype.Component;

@Component("emailNofication")
public class EmailNotification implements NotificationStrategy {

	@Override
	public void send(String message) {
			System.out.println("[Email]"+message + " receive on Email..!");
	}

}
