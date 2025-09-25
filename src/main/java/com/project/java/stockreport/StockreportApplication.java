package com.project.java.stockreport;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.project.java.config.ApplicationConfig;
import com.project.java.form.FrmLogin;

@SpringBootApplication
public class StockreportApplication {
	
	public static ApplicationContext applicationContext;

	public static void main(String[] args) {
		
		
		applicationContext=new AnnotationConfigApplicationContext(ApplicationConfig.class);
		FrmLogin frmLogin=applicationContext.getBean(FrmLogin.class);
		frmLogin.setVisible(true);
	}

}
