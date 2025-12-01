package chain.handlers;

import chain.atm.Currency;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;

class HandlerChainTest {

    @Test
    void testHandlerChain_ValidAmount() {
        CurrencyHandler chain = new FiftyHandler();
        chain.setNext(new TwentyHandler())
             .setNext(new TenHandler());
        
        Map<Integer, Integer> result = new HashMap<>();
        chain.process(new Currency(80), result);
        
        assertEquals(1, result.get(50));
        assertEquals(1, result.get(20));
        assertEquals(1, result.get(10));
    }

    @Test
    void testHandlerChain_ExactDenomination() {
        CurrencyHandler chain = new FiftyHandler();
        chain.setNext(new TwentyHandler())
             .setNext(new TenHandler());
        
        Map<Integer, Integer> result = new HashMap<>();
        chain.process(new Currency(100), result);
        
        assertEquals(2, result.get(50));
        assertNull(result.get(20));
        assertNull(result.get(10));
    }

    @Test
    void testHandlerChain_ThrowsExceptionForUndispensableAmount() {
        CurrencyHandler chain = new FiftyHandler();
        chain.setNext(new TwentyHandler());
        
        Map<Integer, Integer> result = new HashMap<>();
        
        assertThrows(IllegalArgumentException.class, () -> {
            chain.process(new Currency(35), result);
        });
    }
}
