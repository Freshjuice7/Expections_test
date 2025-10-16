public class Main {
    public static void main(String[] args) {

        try {
            BankAccount banka = new BankAccount("Pepa",125,50);
            banka.withdraw(50);
            banka.balance();
            banka.deposit(129);
            banka.balance();
            banka.withdraw(110);
            banka.balance();
            banka.deposit(150);
            banka.balance();
            banka.withdraw(150);
            banka.balance();

        }
       catch (Exception e) {
            System.out.println(e);
       }



        try{
            Bank bank = new Bank();
            BankAccount honza = new BankAccount("honza",25,65);
            bank.add(honza);
            BankAccount lukas = new BankAccount("lukas",69,65);
            bank.add(lukas);
            BankAccount kuba = new BankAccount("uba",42,65);
            bank.add(kuba);

        }
        catch (Exception e) {
            System.out.println(e);
        }

        }
    }
