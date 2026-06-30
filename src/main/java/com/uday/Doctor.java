package com.uday;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("mydoc")
public class Doctor {
	@Value("23")
	final private int id;
	@Value("kl rahul")
	final private String name;
	@Value("40")
	final private int age;
	public Doctor(@Value("101")int id, @Value("virat") String name, @Value("37")  int age) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
	}
//	
//	@Value("63")
//	public void setId(int id) {
//		this.id = id;
//	}
//
//	@Value("Hardik")
//	public void setName(String name) {
//		this.name = name;
//	}
//
//	@Value("33")
//	public void setAge(int age) {
//		this.age = age;
//	}


	@Override
	public String toString() {
		return "Doctor [id=" + id + ", name=" + name + ", age=" + age + "]";
	}
	
	

}
