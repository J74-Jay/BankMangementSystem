package Bankservices;
import Accounts.*;
import java.util.*;
public class Banking {
        private List<AbstractACC> accounts = new ArrayList<>();

        public void addAccount(AbstractACC acc) {
            accounts.add(acc);
            System.out.println("Account Added Successfully: " + acc.getAccNumber());
        }

    public AbstractACC findAccount(String accNumber) {
        for (AbstractACC a : accounts) {
            if (a.getAccNumber().equals(accNumber)) {
                System.out.println("Account found:");
                return a;
            }
        }
        System.out.println("Account not found!");
        return null;
    }
    public void DisplayBalance(String accNumber)
    {
        boolean found=false;
        for (AbstractACC a : accounts) {
            if (a.getAccNumber().equals(accNumber)) {
                System.out.println("Account found:");
                System.out.println("Your Acc Balance =" + a.getBalance());
                found = true;
                return;
            }
        }
            if(found!=true)
                System.out.println("ACCOUNT NOT FOUND");

    }
    public void transferFunds(String fromAccNum,int pin,String toAccNum,double amount) {

             boolean found1 = false;
             boolean found2= false;
        if (amount <= 0) {
            System.out.println("Enter valid amount to transfer");
            return;
        }

        for (AbstractACC a : accounts) {
            if (a.getAccNumber().equals(fromAccNum)) {
                found1 = true;
                for (AbstractACC b : accounts) {
                    if (b.getAccNumber().equals(toAccNum)) {
                        found2 = true;
                        if (a.getBalance() > amount) {
                            a.withdraw(amount);
                            b.deposit(amount);
                            System.out.println("Amount successfully transferred from " + fromAccNum + " to " + toAccNum);
                        } else {
                            System.out.println("insufficient funds");
                        }
                        return;
                    }
                }
            }
        }
        if(found1!=true || found2!=true) {
            System.out.println("Pleace check the account numbers ACCNOTFOUND");
        }

    }

    public boolean Authentication(String accNum,int mpin) {
        for (AbstractACC a : accounts) {
            if (a.getAccNumber().equals(accNum) && a.getPin()==mpin) {
               return true;
            }
        }
        return false;
    }

    public void ForgotPin(String acc)
    {
       AbstractACC fgp= findAccount(acc);//if null gives null pointer exception
       if(fgp!=null) {
           System.out.println("Your Account Number " + acc + " Your Pin is " + fgp.getPin());
       }
    }

    public void displayAll() {
            int index=1;
            for (AbstractACC a : accounts) {
                a.display();
                System.out.println("--------------------"+index);
                index++;
            }
        }
    }





