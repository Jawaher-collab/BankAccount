package org.example;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class BankAccountTest {

    BankAccount account;

    // Runs once before all tests
    @BeforeAll
    static void beforeAll() {
        System.out.println("Start Tests");
    }

    //  Runs before each test
    @BeforeEach
    void setUp() {
        account = new BankAccount(100);
    }

    //  Runs after each test
    @AfterEach
    void tearDown() {
        System.out.println("Test Finished");
    }

    // Runs once after all tests
    @AfterAll
    static void afterAll() {
        System.out.println("All Tests Done");
    }

    // Disabled test
    @Disabled
    @Test
    void disabledTest() {
        assertEquals(1, 2);
    }

    // AAA Pattern
    @Test
    void deposit_validAmount_increasesBalance() {
        // Arrange (already in setUp)

        // Act
        account.deposit(50);

        // Assert
        assertEquals(150, account.getBalance());
    }

    //  Exception Testing
    @Test
    void deposit_negativeAmount_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            account.deposit(-10);
        });
    }

    //  Parameterized Test
    @ParameterizedTest
    @CsvSource({
            "100, 10, 110",
            "200, 50, 250",
            "50, 25, 75"
    })
    void deposit_multipleValues(double initial, double amount, double expected) {
        BankAccount acc = new BankAccount(initial);
        acc.deposit(amount);
        assertEquals(expected, acc.getBalance());
    }

    //  assertTrue example
    @Test
    void balance_shouldBePositive() {
        assertTrue(account.getBalance() > 0);
    }
}