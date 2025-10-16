import javax.security.auth.login.AccountNotFoundException;
import java.util.ArrayList;
public class Bank {
    ArrayList<BankAccount> accounts = new ArrayList<BankAccount>();


    public void add(BankAccount account) {
        accounts.add(account);
    }

public void transfer(BankAccount from, BankAccount to, double amount) throws AccountNotFoundException {
    for (BankAccount account : accounts) {
        if(account.equals(from)) {
            BankAccount a = accounts.get(accounts.indexOf(from));
        }
        else {
            throw new AccountNotFoundException("Účet nebyl nalezen!");
        }
    }
    for (BankAccount account : accounts) {
        if(account.equals(to)) {
            BankAccount b = accounts.get(accounts.indexOf(to));
        }
        else {
            throw new AccountNotFoundException("Účet nebyl nalezen!");
        }
    }




}




}
