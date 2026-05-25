package com.learningjourney.mahi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class MahiApplication {

	public static void main(String[] args) {
		ApplicationContext applicationContext=SpringApplication.run(MahiApplication.class, args);

		System.out.println("Getting singleton bean");
		SingletonBean s1=applicationContext.getBean(SingletonBean.class);
		SingletonBean s2=applicationContext.getBean(SingletonBean.class);

		System.out.println(s1==s2);
		System.out.println("-------");
	}

}
