package com.lpu.onetoone;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Aadhar {
	@Id
	private int id;
	private String loc;
	@OneToOne (mappedBy = "adhar") //removes the PK(person_id) of another table and establist the bidirectional connection
	private Person person;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getLoc() {
		return loc;
	}
	public void setLoc(String loc) {
		this.loc = loc;
	}
	public Person getPerson() {
		return person;
	}
	public void setPerson(Person person) {
		this.person = person;
	}
	public Aadhar(int id, String loc, Person person) {
		this.id = id;
		this.loc = loc;
		this.person = person;
	}
	public Aadhar() {
		
	}
}
