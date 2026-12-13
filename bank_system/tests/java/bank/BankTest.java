package bank;


import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

class BankTest {

    @Test
    void createAccountTest() {
        Bank bank = new Bank();

        Account account = bank.createAccount(1, "Ivan", 1000);

        assertEquals(1, account.getID());
        assertEquals("Ivan", account.getName());
        assertEquals(1000, account.getBalance());
    }

    @Test
    void depositTest() {
        Bank bank = new Bank();
        Account account = bank.createAccount(1, "Ivan", 1000);

        bank.deposit(1, 500);

        assertEquals(1500, account.getBalance());
    }

    @Test
    void withdrawTest() {
        Bank bank = new Bank();
        Account account = bank.createAccount(1, "Ivan", 1000);

        bank.withdraw(1, 300);

        assertEquals(700, account.getBalance());
    }

    @Test
    void withdrawMoreThanBalanceTest() {
        Bank bank = new Bank();
        Account account = bank.createAccount(1, "Ivan", 1000);

        assertThrows(
                IllegalArgumentException.class,
                () -> bank.withdraw(1, 1500)
        );

        assertEquals(1000, account.getBalance());
    }

    @Test
    void duplicateAccountTest() {
        Bank bank = new Bank();

        bank.createAccount(1, "Ivan", 1000);

        assertThrows(
                IllegalArgumentException.class,
                () -> bank.createAccount(1, "Petr", 500)
        );
    }

    @Test
    void depositNegativeAmountTest() {
        Bank bank = new Bank();
        Account account = bank.createAccount(1, "Ivan", 1000);

        assertThrows(
                IllegalArgumentException.class,
                () -> bank.deposit(1, -500)
        );

        assertEquals(1000, account.getBalance());
    }

    @Test
    void withdrawZeroTest() {
        Bank bank = new Bank();
        Account account = bank.createAccount(1, "Ivan", 1000);

        assertThrows(
                IllegalArgumentException.class,
                () -> bank.withdraw(1, 0)
        );

        assertEquals(1000, account.getBalance());
    }

    @Test
    void nonexistentAccountTest() {
        Bank bank = new Bank();

        assertThrows(
                IllegalArgumentException.class,
                () -> bank.deposit(999, 500)
        );
    }

    @Test
    void negativeInitialBalanceTest() {
        Bank bank = new Bank();

        assertThrows(
                IllegalArgumentException.class,
                () -> bank.createAccount(1, "Ivan", -100)
        );
    }
}
