package com.nit.main;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.config.AppConfig;
import com.nit.sbean.NotificationService;

public class NotificationApp {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
		NotificationService ns = ctx.getBean("notificatinService", NotificationService.class);
		System.out.println("Enter your Message : ");
		String msg  = sc.nextLine();
		
		 ns.notifyUser(msg);
	}

}
