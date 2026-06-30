package com.uday;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("myemp")
public class Employee {
	
	private int id;
	
	private String name;
	
	private String age;
	
	
	
	@Value("3")
	public void setId(int id) {
		this.id = id;
	}

	@Value("rohit")
	public void setName(String name) {
		this.name = name;
	}
	
	@Value("18")
	public void setAge(String age) {
		this.age = age;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", age=" + age + "]";
	}
	
}
