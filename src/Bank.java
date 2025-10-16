import javax.security.auth.login.AccountNotFoundException;
import java.util.ArrayList;
public class Bank {
    ArrayList<BankAccount> accounts = new ArrayList<BankAccount>();


    public void add(BankAccount account) {
        accounts.add(account);
    }

public void transfer(BankAccount from, BankAccount to, double amount) throws AccountNotFoundException,InsufficientFundsException {

    for (BankAccount account : accounts) {
        if(account.getAccountNumber() == from.getAccountNumber()) {
            account.withdraw(amount);
        }
        else {
            throw new AccountNotFoundException("Účet nebyl nalezen!");
        }
    }
    for (BankAccount account : accounts) {
        if(account.getAccountNumber() == to.getAccountNumber()) {
            account.deposit(amount);
        }
        else {
            throw new AccountNotFoundException("Účet nebyl nalezen!");
        }
    }




}




}
