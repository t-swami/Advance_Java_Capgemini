package com.lpu.manytomany;

import java.util.List;

import jakarta.persistence.Cacheable;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Cacheable
@Entity
public class Students {
	@Id
	private int id;
	private String name;
	private long phone;
	
	@ManyToMany
	private List<Subjects> sub;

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

	public long getPhone() {
		return phone;
	}

	public void setPhone(long phone) {
		this.phone = phone;
	}

	public List<Subjects> getSub() {
		return sub;
	}

	public void setSub(List<Subjects> sub) {
		this.sub = sub;
	}

	public Students() {
		super();
	}

	public Students(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
	
}
