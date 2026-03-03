package com.lpu.onetomany;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Account {
	@Id
	private int id;
	private String name;
	private double bal;
	
	@ManyToOne
	@JoinColumn(name = "b_id")
	private Bank bank;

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

	public double getBal() {
		return bal;
	}

	public void setBal(double bal) {
		this.bal = bal;
	}

	public Bank getBank() {
		return bank;
	}

	public void setBank(Bank bank) {
		this.bank = bank;
	}

	public Account() {
		super();
	}

	public Account(int id, String name, double bal) {
		super();
		this.id = id;
		this.name = name;
		this.bal = bal;
	}
	

	public Account(int id, String name, double bal, Bank bank) {
		super();
		this.id = id;
		this.name = name;
		this.bal = bal;
		this.bank = bank;
	}

	@Override
	public String toString() {
		return "Account [id=" + id + ", name=" + name + ", bal=" + bal + "]";
	}
	
}
