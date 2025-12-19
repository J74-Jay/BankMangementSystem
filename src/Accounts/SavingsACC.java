package Accounts;

public class SavingsACC extends AbstractACC {
    private static final double intrestrate = 0.05;

    private static int accCounter = 1000; // add this line near top of class

    public SavingsACC(String accName, double balance,int Pin) {
        super("SAV" + (++accCounter), accName, balance,Pin);
    }


    public void setIntrest(double intrest) {
        // directly using getBalance and setBalance to modify safely
        double newBal = getBalance() * intrestrate;
        setBalance(newBal);
    }

    @Override
    public boolean deposit(double amount) {
        if (amount > 1) {
            setBalance(amount);
            System.out.println("Amount deposited: " + amount);
            return true;
        } else {
            System.out.println("Please enter valid amount");
            return false;
        }
    }

    @Override
    public boolean withdraw(double amount) {
        // corrected logical condition
        if (amount > 0 && amount <= getBalance()) {
            setBalance(-amount);
            System.out.println("Amount withdrawn: " + amount);
            return true;
        } else {
            System.out.println("INVALID AMOUNT TRANSACTION FAILED");
            return false;
        }
    }

    @Override
    public double getBalance() {
        return super.getBalance();
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Intrest rate = "+intrestrate );
    }
}
