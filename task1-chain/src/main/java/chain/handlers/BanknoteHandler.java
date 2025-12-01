package chain.handlers;

import chain.atm.Currency;
import java.util.Map;

public abstract class BanknoteHandler extends CurrencyHandler {
    protected final int denomination;
    
    public BanknoteHandler(int denomination) {
        this.denomination = denomination;
    }
    
    @Override
    public void process(Currency currency, Map<Integer, Integer> result) {
        int amount = currency.getAmount();
        
        if (amount >= denomination) {
            int count = amount / denomination;
            int remainder = amount % denomination;
            
            result.put(denomination, count);
            
            if (remainder > 0 && next != null) {
                next.process(new Currency(remainder), result);
            } else if (remainder > 0) {
                throw new IllegalArgumentException("Cannot dispense amount: $" + remainder + " remaining");
            }
        } else if (next != null) {
            next.process(currency, result);
        } else {
            throw new IllegalArgumentException("Cannot dispense amount: $" + amount);
        }
    }
}
