package com.bank.app;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit 5 test class for BankService, Account, and SavingsAccount.
 * Contains 15+ test cases covering positive, negative, boundary, and parameterized scenarios.
 */
@DisplayName("Bank Account Manager Tests")
class BankServiceTest {

    private static BankService service;
    private Account testAccount;

    @BeforeAll
    @DisplayName("Initialize shared resources")
    static void initAll() {
        System.out.println("Starting Bank Account Manager test suite...");
    }

    @AfterAll
    @DisplayName("Cleanup shared resources")
    static void tearDownAll() {
        System.out.println("Test suite completed.");
    }

    @BeforeEach
    @DisplayName("Set up fresh BankService and test account")
    void setUp() {
        service = new BankService();
        testAccount = service.createAccount("Test User", 1000.0, 3.5);
    }

    @AfterEach
    @DisplayName("Tear down test state")
    void tearDown() {
        service = null;
        testAccount = null;
    }

    // ─── Positive Tests ────────────────────────────────────────────────

    @Test
    @DisplayName("TC01: Create account successfully")
    void testCreateAccount() {
        Account acc = service.createAccount("Alice", 500.0, 2.5);
        assertNotNull(acc);
        assertEquals("Alice", acc.getHolderName());
        assertEquals(500.0, acc.getBalance());
        assertEquals("Savings", acc.getAccountType());
    }

    @Test
    @DisplayName("TC02: Deposit money successfully")
    void testDeposit() {
        testAccount.deposit(250.0);
        assertEquals(1250.0, testAccount.getBalance());
    }

    @Test
    @DisplayName("TC03: Withdraw money successfully")
    void testWithdraw() throws InsufficientFundsException {
        testAccount.withdraw(300.0);
        assertEquals(700.0, testAccount.getBalance());
    }

    @Test
    @DisplayName("TC04: Transfer money between accounts")
    void testTransfer() throws InsufficientFundsException {
        Account acc2 = service.createAccount("Bob", 200.0, 1.0);
        service.transfer(testAccount.getAccountNumber(), acc2.getAccountNumber(), 100.0);
        assertEquals(900.0, testAccount.getBalance());
        assertEquals(300.0, acc2.getBalance());
    }

    @Test
    @DisplayName("TC05: View transaction history")
    void testTransactionHistory() {
        testAccount.deposit(100.0);
        assertFalse(testAccount.getTransactionHistory().isEmpty());
        assertTrue(testAccount.getTransactionHistory().size() >= 2);
    }

    // ─── Negative Tests ────────────────────────────────────────────────

    @Test
    @DisplayName("TC06: Withdraw more than balance throws exception")
    void testWithdrawInsufficientFunds() {
        assertThrows(InsufficientFundsException.class, () -> testAccount.withdraw(5000.0));
    }

    @Test
    @DisplayName("TC07: Deposit negative amount throws exception")
    void testDepositNegative() {
        assertThrows(IllegalArgumentException.class, () -> testAccount.deposit(-100.0));
    }

    @Test
    @DisplayName("TC08: Withdraw zero amount throws exception")
    void testWithdrawZero() {
        assertThrows(IllegalArgumentException.class, () -> testAccount.withdraw(0));
    }

    @Test
    @DisplayName("TC09: Create account with empty name throws exception")
    void testCreateAccountEmptyName() {
        assertThrows(IllegalArgumentException.class, () -> service.createAccount("", 100.0, 1.0));
    }

    @Test
    @DisplayName("TC10: Get non-existent account throws exception")
    void testGetNonExistentAccount() {
        assertThrows(IllegalArgumentException.class, () -> service.getAccount("ACC9999"));
    }

    @Test
    @DisplayName("TC11: Transfer to same account throws exception")
    void testTransferSameAccount() {
        assertThrows(IllegalArgumentException.class,
                () -> service.transfer(testAccount.getAccountNumber(), testAccount.getAccountNumber(), 50.0));
    }

    // ─── Boundary Tests ────────────────────────────────────────────────

    @Test
    @DisplayName("TC12: Create account with zero balance")
    void testCreateAccountZeroBalance() {
        Account acc = service.createAccount("Zero", 0.0, 1.0);
        assertEquals(0.0, acc.getBalance());
    }

    @Test
    @DisplayName("TC13: Withdraw exact balance succeeds")
    void testWithdrawExactBalance() throws InsufficientFundsException {
        testAccount.withdraw(1000.0);
        assertEquals(0.0, testAccount.getBalance());
    }

    // ─── Parameterized Tests ───────────────────────────────────────────

    @ParameterizedTest
    @ValueSource(doubles = {10.0, 50.0, 100.0, 999.99})
    @DisplayName("TC14: Deposit various valid amounts")
    void testDepositVariousAmounts(double amount) {
        double before = testAccount.getBalance();
        testAccount.deposit(amount);
        assertEquals(before + amount, testAccount.getBalance(), 0.001);
    }

    @ParameterizedTest
    @ValueSource(doubles = {-1.0, -100.0, -0.01})
    @DisplayName("TC15: Deposit negative amounts throws exception")
    void testDepositNegativeAmounts(double amount) {
        assertThrows(IllegalArgumentException.class, () -> testAccount.deposit(amount));
    }

    @Test
    @DisplayName("TC16: SavingsAccount interest rate getter/setter")
    void testInterestRate() {
        SavingsAccount sa = new SavingsAccount("ACC0001", "Test", 100.0, 5.0);
        assertEquals(5.0, sa.getInterestRate());
        sa.setInterestRate(7.5);
        assertEquals(7.5, sa.getInterestRate());
    }
}
