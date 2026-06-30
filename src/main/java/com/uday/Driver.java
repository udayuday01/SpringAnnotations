package com.uday;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Driver {
	public static void main(String[] args) {
		ApplicationContext applicationContext=
				new ClassPathXmlApplicationContext("config.xml");
//		Demo d1 =applicationContext.getBean(Demo.class);
//		Student s1 =(Student) applicationContext.getBean("mystudent");
//		Employee e1=(Employee) applicationContext.getBean("myemp");
//		
//		
//		d1.test();
//		System.out.println(s1);
//		System.out.println(e1);
		System.out.println(applicationContext.getBean("mydoc"));
		
	}

}
