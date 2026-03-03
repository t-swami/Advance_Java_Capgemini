package hibernetlifecycle;

import java.util.List;

import com.lpu.onetomany.Account;
import com.lpu.onetomany.Bank;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class BankAccountDriver implements BankAccountCRUD{
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	EntityManager em = emf.createEntityManager();
	EntityTransaction et = em.getTransaction();

	@Override
	public void saveBank(Bank bank) {
		// TODO Auto-generated method stub
		et.begin();
		em.persist(bank);
		et.commit();
		
	}

	@Override
	public void updateBank(int id) {
		// TODO Auto-generated method stub
		Bank b = em.find(Bank.class, id);
		b.setName("Rish");
		b.setLocation("Phg");
		et.begin();
		em.merge(b);
		et.commit();
		
	}

	@Override
	public Bank findBankById(int id) {
		// TODO Auto-generated method stub
		Bank b = em.find(Bank.class, id);
		return b;
	}

	@Override
	public Bank findBankByName(String name) {
		// TODO Auto-generated method stub
		Query q = em.createQuery("select b from Bank b where b.name=:name");
		q.setParameter("name", name);
		return (Bank) q.getSingleResult();
	}

	@Override
	public void assignAccountToBank(int bankId, Account newAccount) {
		// TODO Auto-generated method stub
		Bank b = em.find(Bank.class, bankId);
		List<Account> l = b.getAccounts();
		l.add(newAccount);
		b.setAccounts(l);
		newAccount.setBank(b);
		et.begin();
		em.merge(b);
		et.commit();
	}

	@Override
	public void assignAccountsToBank(int bankId, List<Account> accounts) {
		// TODO Auto-generated method stub
		Bank b = em.find(Bank.class, bankId);
		List<Account> li = b.getAccounts();
//		for(Account a : accounts) {
//			li.add(a);
//		}
		li.addAll(accounts);
		b.setAccounts(li);
		
		et.begin();
		em.merge(b);
		et.commit();
		
	}

	@Override
	public List<Account> findAllAccountsInBank(int bankId) {
		// TODO Auto-generated method stub
		Bank b = em.find(Bank.class, bankId);
		return b.getAccounts();
	}
}
