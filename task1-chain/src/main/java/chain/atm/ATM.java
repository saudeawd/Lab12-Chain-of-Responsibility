package chain.atm;

import chain.handlers.*;
import java.util.HashMap;
import java.util.Map;

public class ATM {
    private final CurrencyHandler chain;
    
    public ATM() {
        this.chain = new FiftyHandler();
        chain.setNext(new TwentyHandler())
             .setNext(new TenHandler());
    }
    
    public WithdrawalResult withdraw(int amount) {
        if (amount <= 0) {
            return new WithdrawalResult(false, "Amount must be positive", null);
        }
        
        if (amount % 10 != 0) {
            return new WithdrawalResult(false, "Amount must be multiple of 10", null);
        }
        
        try {
            Map<Integer, Integer> result = new HashMap<>();
            chain.process(new Currency(amount), result);
            return new WithdrawalResult(true, "Successfully dispensed $" + amount, result);
        } catch (IllegalArgumentException e) {
            return new WithdrawalResult(false, e.getMessage(), null);
        }
    }
}
