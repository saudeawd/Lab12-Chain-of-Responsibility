package chain;

import chain.atm.ATM;
import chain.atm.WithdrawalResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;

class ATMTest {
    private ATM atm;

    @BeforeEach
    void setUp() {
        atm = new ATM();
    }

    @Test
    void testValidWithdrawal_MultipleDenominations() {
        WithdrawalResult result = atm.withdraw(180);
        
        assertTrue(result.isSuccess());
        assertEquals("Successfully dispensed $180", result.getMessage());
        
        Map<Integer, Integer> banknotes = result.getBanknotes();
        assertEquals(3, banknotes.get(50));
        assertEquals(1, banknotes.get(20));
        assertEquals(1, banknotes.get(10));
    }

    @Test
    void testValidWithdrawal_SingleDenomination() {
        WithdrawalResult result = atm.withdraw(100);
        
        assertTrue(result.isSuccess());
        Map<Integer, Integer> banknotes = result.getBanknotes();
        assertEquals(2, banknotes.get(50));
        assertNull(banknotes.get(20));
        assertNull(banknotes.get(10));
    }

    @Test
    void testInvalidAmount_Negative() {
        WithdrawalResult result = atm.withdraw(-50);
        
        assertFalse(result.isSuccess());
        assertEquals("Amount must be positive", result.getMessage());
        assertNull(result.getBanknotes());
    }

    @Test
    void testInvalidAmount_NotMultipleOfTen() {
        WithdrawalResult result = atm.withdraw(55);
        
        assertFalse(result.isSuccess());
        assertEquals("Amount must be multiple of 10", result.getMessage());
    }

    @Test
    void testValidWithdrawal_ThirtyDollars() {
        WithdrawalResult result = atm.withdraw(30);
        
        assertTrue(result.isSuccess());
        Map<Integer, Integer> banknotes = result.getBanknotes();
        assertEquals(1, banknotes.get(20));
        assertEquals(1, banknotes.get(10));
        assertNull(banknotes.get(50));
    }

    @Test
    void testValidWithdrawal_SeventyDollars() {
        WithdrawalResult result = atm.withdraw(70);
        
        assertTrue(result.isSuccess());
        Map<Integer, Integer> banknotes = result.getBanknotes();
        assertEquals(1, banknotes.get(50));
        assertEquals(1, banknotes.get(20));
        assertNull(banknotes.get(10));
    }

    @Test
    void testBoundary_ZeroAmount() {
        WithdrawalResult result = atm.withdraw(0);
        
        assertFalse(result.isSuccess());
        assertEquals("Amount must be positive", result.getMessage());
    }
}
