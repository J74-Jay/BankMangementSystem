package Accounts;

public class currentAcc extends AbstractACC{
    private static final double intrest=0.08;
    private double overdraftlimt;
    private static int accCounter = 2000; // add this line near top of class

    public currentAcc(String accName, double balance, double overdraftlimt,int Pin) {
        super("CUR" + (++accCounter), accName, balance,Pin);
        this.overdraftlimt = overdraftlimt;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
            return false;
        }

        double available = getBalance() + overdraftlimt;
        if (amount <= available) {
            setBalance(-amount);
            System.out.println("Withdraw successful");
            return true;
        } else {
            System.out.println("Withdraw failed: insufficient funds including overdraft limit");
            return false;
        }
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

    public void setIntrest(double intrest) {
        // directly using getBalance and setBalance to modify safely
        double newBal = getBalance() * intrest;
        setBalance(newBal);
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Intrestrate = "+intrest);
    }
}
