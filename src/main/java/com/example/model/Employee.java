package com.example.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Employee {
	private int id;
	private String name;
	private String dob;
	private String position;
	private String department;
	private Integer departmentId;
	
	public Employee () {
		
	}
	public Employee(int id, String name, String dob, String position, String department) {
		this.id = id;
		this.name=name;
		this.dob =dob;
		this.position = position;
		this.department= department;
	}
}
