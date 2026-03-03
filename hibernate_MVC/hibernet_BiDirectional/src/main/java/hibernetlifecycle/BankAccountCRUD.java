package hibernetlifecycle;

import java.util.List;

import com.lpu.onetomany.Account;
import com.lpu.onetomany.Bank;

public interface BankAccountCRUD {
	
	void saveBank(Bank bank);
	
	void updateBank(int id);	
	
	Bank findBankById(int id);
	
	Bank findBankByName(String name);
	
	void assignAccountToBank(int bankId, Account newAccount);
	
	void assignAccountsToBank(int bankId, List<Account> accounts);
	
	List<Account> findAllAccountsInBank(int bankId);
}
