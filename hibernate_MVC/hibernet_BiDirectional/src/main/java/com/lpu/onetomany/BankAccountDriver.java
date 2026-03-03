package com.lpu.onetomany;

import java.util.*;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class BankAccountDriver {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Bank b = new Bank();
		b.setId(11);
		b.setName("SBI");
		b.setLocation("LUD");
		
		Account a1 = new Account();
		a1.setId(101);
		a1.setName("Rishi");
		a1.setBal(150);
		
		Account a2 = new Account();
		a2.setId(102);
		a2.setName("Raju");
		a2.setBal(150);
		
		List<Account> list = new ArrayList<>();
		list.add(a1);
		list.add(a2);
		b.setAccounts(list);
		
		a1.setBank(b);
		a2.setBank(b);
		
		et.begin();
		em.persist(a1);
		em.persist(a2);
		em.persist(b);
		et.commit();
	}
}
