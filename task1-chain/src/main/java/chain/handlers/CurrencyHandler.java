package chain.handlers;

import chain.atm.Currency;
import java.util.Map;

public abstract class CurrencyHandler {
    protected CurrencyHandler next;
    
    public CurrencyHandler setNext(CurrencyHandler next) {
        this.next = next;
        return next;
    }
    
    public abstract void process(Currency currency, Map<Integer, Integer> result);
}
