package chain.atm;

import java.util.Map;

public class WithdrawalResult {
    private final boolean success;
    private final String message;
    private final Map<Integer, Integer> banknotes;
    
    public WithdrawalResult(boolean success, String message, Map<Integer, Integer> banknotes) {
        this.success = success;
        this.message = message;
        this.banknotes = banknotes;
    }
    
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
    public Map<Integer, Integer> getBanknotes() { return banknotes; }
}
