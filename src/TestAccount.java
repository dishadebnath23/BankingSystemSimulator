import com.bankingsystem.model.Account;

public class TestAccount {
    public static void main(String[] args) {
        Account acc = new Account("ACC001", "Disha Debnath");
        acc.deposit(1000);
        acc.withdraw(250);
        System.out.println("Final Balance: " + acc.getBalance());
    }
}
