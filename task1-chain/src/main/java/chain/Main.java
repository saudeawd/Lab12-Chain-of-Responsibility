package chain;

import chain.atm.ATM;
import chain.atm.WithdrawalResult;

public class Main {
    public static void main(String[] args) {
        ATM atm = new ATM();
        
        int[] amounts = {180, 70, 30, 125, -50, 55};
        
        for (int amount : amounts) {
            System.out.println("\n=== Withdrawing $" + amount + " ===");
            WithdrawalResult result = atm.withdraw(amount);
            
            if (result.isSuccess()) {
                System.out.println("Success: " + result.getMessage());
                System.out.println("Banknotes:");
                result.getBanknotes().forEach((denom, count) -> 
                    System.out.println("  $"+ denom + ": " + count + " notes"));
            } else {
                System.out.println("Failed: " + result.getMessage());
            }
        }
    }
}
