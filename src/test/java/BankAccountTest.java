import com.example.BankAccount;
import org.junit.jupiter.api.Assertions;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Test bank class")
public class BankAccountTest {

    @Test
    @DisplayName("Withdraw 200 successfully")
    public void testWithdraw(){
        BankAccount bankAccount = new BankAccount(500, 100);
        bankAccount.withdraw(200);
        Assertions.assertEquals(300, bankAccount.getBalance());

    }

    @Test
    @DisplayName("Deposit 500 successfully")
    public void testDeposit(){
        BankAccount bankAccount = new BankAccount(300,0);
        bankAccount.deposit(300);
        Assertions.assertEquals(600, bankAccount.getBalance());

    }
}
