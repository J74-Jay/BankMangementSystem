package Accounts;

public abstract class AbstractACC {
    private String accNumber;
    private String accName;
    private double balance;
    private int Pin;
    public AbstractACC(String accNumber, String accName, double balance,int Pin) {
        this.accNumber = accNumber;
        this.accName = accName;
        this.balance = balance;
        this.Pin=Pin;
    }

    public double getBalance() {
        return balance;
    }

    public int getPin() {
        return Pin;
    }

    public double setBalance(double amount) {
        balance += amount;
        return balance;
    }

    public String getAccNumber() {
        return accNumber;
    }

    public String getAccName() {
        return accName;
    }

    // made them abstract because subclasses define how they work
    public abstract boolean deposit(double amount);
    public abstract boolean withdraw(double amount);

    public void display() {
        System.out.println("ACC NUMBER: " + getAccNumber());
        System.out.println("ACC NAME: " + getAccName());
        System.out.println("ACC BALANCE: " + getBalance());
    }
}
