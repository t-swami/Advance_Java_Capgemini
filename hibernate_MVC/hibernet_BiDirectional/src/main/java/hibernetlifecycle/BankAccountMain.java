package hibernetlifecycle;

import java.util.*;

import com.lpu.onetomany.Account;
import com.lpu.onetomany.Bank;

public class BankAccountMain {
	public static void main(String[] args) {
		Account a1 = new Account(1, "Rishi", 36478);
		Account a2 = new Account(2, "poori", 20);
		Account a3 = new Account(3, "udaya", 5);
		List<Account> accounts = new ArrayList<>(Arrays.asList(a1, a2, a3));
		Bank b1 = new Bank(102, "SBI", "Phag", accounts);
		a1.setBank(b1);
		a2.setBank(b1);
		a3.setBank(b1);
		BankAccountDriver bc = new BankAccountDriver();
		
		//1
		bc.saveBank(b1);
		//2
		bc.updateBank(102);
		//3
		System.out.println(bc.findBankById(102));
		//4
		System.out.println(bc.findBankByName("Rish"));
		//5
		Account a4 = new Account(4, "raju", 46383, b1);
		bc.assignAccountToBank(102, a4);
		//6
		Account a5 = new Account(5, "sohel", 538, b1);
		Account a6 = new Account(6, "jotham", 591, b1);
		List<Account> la = new ArrayList<>(Arrays.asList(a5, a6));
		bc.assignAccountsToBank(102, la);
//		7
		List<Account> list = bc.findAllAccountsInBank(102);
		for(Account a : list) {
			System.out.println(a);
		}
	}
}
