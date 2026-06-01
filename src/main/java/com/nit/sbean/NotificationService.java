package com.nit.sbean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("notificatinService")
public class NotificationService {
	
	@Autowired
	@Qualifier("watsappNotification")
	NotificationStrategy strategy;
	
	
	public void notifyUser(String message) {
		strategy.send(message);
	}

}
