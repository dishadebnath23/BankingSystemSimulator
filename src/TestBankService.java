import com.bankingsystem.service.BankService;
import com.bankingsystem.model.Account;
import com.bankingsystem.exception.*;

public class TestBankService {
    public static void main(String[] args) {
        try {
            BankService bank = new BankService();

            Account a1 = bank.createAccount("Disha Debnath");
            Account a2 = bank.createAccount("Amit Roy");

            System.out.println(a1);
            System.out.println(a2);

            bank.deposit(a1.getAccountNumber(), 1000);
            bank.withdraw(a1.getAccountNumber(), 200);
            bank.transfer(a1.getAccountNumber(), a2.getAccountNumber(), 300);

            System.out.println("Final Balance A1: " + bank.showBalance(a1.getAccountNumber()));
            System.out.println("Final Balance A2: " + bank.showBalance(a2.getAccountNumber()));

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
