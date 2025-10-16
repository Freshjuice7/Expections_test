public class BankAccount {
    String owner;
    int accountNumber;
    double balance;

    BankAccount(String owner, int accountNumber, double balance)  {
        setOwner(owner);
        setAccountNumber(accountNumber);
        setBalance(balance);

    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
        else {
            throw new IllegalArgumentException("Záporná částka");
        }
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > 0 && balance >= amount) {
            balance = balance - amount;

        } else if (amount<0) {
            throw new IllegalArgumentException("Záporná částka");
        } else if (balance<amount) {
            throw new InsufficientFundsException("Nedostatečný zůstatek na účtě");

        }
    }


    public void balance(){
        System.out.println(balance);
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        if(owner.length()>0) {
            this.owner = owner;
        } else if (owner.isEmpty()) {
            throw new IllegalArgumentException("Prázdný název majitele");
        }


    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        if(accountNumber<0) {
            throw new IllegalArgumentException("číslo účtu nemůže být záporné!!");

        } else if (accountNumber>0) {
            this.accountNumber = accountNumber;

        }


    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if(balance>0) {
            this.balance = balance;
        } else if (balance<0) {
            throw new IllegalArgumentException("Základní zůstatek nemůže být záporný!!");
        }
    }
}
