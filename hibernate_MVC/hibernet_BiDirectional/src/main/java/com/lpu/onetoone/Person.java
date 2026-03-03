package com.lpu.onetoone;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity 
public class Person {
	@Id
	private int id;
	private String name;
	@JoinColumn //it will keep the PK(adhar_id) of another table in this
	@OneToOne
	private Aadhar adhar;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Aadhar getAdhar() {
		return adhar;
	}
	public void setAdhar(Aadhar adhar) {
		this.adhar = adhar;
	}
	public Person(int id, String name, Aadhar adhar) {
		this.id = id;
		this.name = name;
		this.adhar = adhar;
	}
	public Person() {
		
	}
	
}
