package com.telusko.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.telusko.config.Password;
import com.telusko.service.Service;

public class LaunchMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ApplicationContext context=new ClassPathXmlApplicationContext("applicationConfig.xml");

//		
		Password pass=context.getBean(Password.class);
		//Password pass = (Password) context.getBean("pass");
		pass.passwordGenerated();
//		
//	//	Service service=(Service) context.getBean("ser");
//		Service service = context.getBean("ser", Service.class);
//		service.logic();
	}

}
