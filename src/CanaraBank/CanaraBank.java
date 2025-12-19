package CanaraBank;
import java.util.*;
import Accounts.*;
import Bankservices.*;

public class CanaraBank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Banking bank = new Banking();

        while (true) {
            System.out.println("\n===== CANARA BANK MENU =====");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Display All Accounts");
            System.out.println("6. Display Balance");
            System.out.println("7. Transfer funds");
            System.out.println("8. Forgot Pin");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Enter Account Name: ");
                    String sAccName = sc.nextLine();
                    System.out.print("Enter Balance: ");
                    double sBal = sc.nextDouble();
                    sc.nextLine();
                    System.out.println("Enter Your Pin: ");
                    int Mpinn=sc.nextInt();
                    SavingsACC sacc = new SavingsACC(sAccName, sBal,Mpinn);
                    bank.addAccount(sacc);
                    System.out.println("Your new Savings Account Number is: " + sacc.getAccNumber());
                    sacc.display();
                    break;

                case 2:
                    System.out.print("Enter Account Name: ");
                    String cAccName = sc.nextLine();
                    System.out.print("Enter Balance: ");
                    double cBal = sc.nextDouble();
                    System.out.print("Enter Overdraft Limit: ");
                    double limit = sc.nextDouble();
                    sc.nextLine();
                    System.out.println("Enter Your Pin: ");
                    int Mpin=sc.nextInt();
                    currentAcc cacc = new currentAcc(cAccName, cBal, limit,Mpin);
                    bank.addAccount(cacc);
                    System.out.println("Your new Current Account Number is: " + cacc.getAccNumber());
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    String dAcc = sc.nextLine();
                    AbstractACC da = bank.findAccount(dAcc);
                    if (da != null) {
                        System.out.print("Enter amount to deposit: ");
                        double amt = sc.nextDouble();
                        sc.nextLine();
                        da.deposit(amt);
                    }
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    String wAcc = sc.nextLine();
                    AbstractACC wa = bank.findAccount(wAcc);
                    if (wa != null) {
                        int attempts=3;
                        boolean isAuth=false;
                        int mpin=0;
                        while(attempts>0) {
                            System.out.println("Please Enter the Pin: ");
                            mpin = sc.nextInt();
                            sc.nextLine();
                            isAuth=bank.Authentication(wAcc,mpin);
                            if(isAuth==true)
                            {
                                System.out.println("Authentication Successful");
                                break;
                            }
                            else{
                                attempts--;
                                System.out.println("Authentication fail!! Number of attempts: "+attempts);
                            }
                        }
                        if (isAuth==false) {
                            System.out.println("Authentication Failed. Transaction cancelled.");
                            break;
                        }
                        System.out.print("Enter amount to withdraw: ");
                        double amt = sc.nextDouble();
                        sc.nextLine();
                        wa.withdraw(amt);
                    }
                    break;

                case 5:
                    bank.displayAll();
                    break;
                case 6:
                    System.out.println("Enter Your AccNUmber: ");
                    String acc1=sc.nextLine();
                    bank.DisplayBalance(acc1);
                    break;
                case 7:
                    System.out.println("Please Enter Your ACCNUMBER: ");
                    String fromAcc=sc.nextLine();
                    int attempts=3;
                    boolean isAuth=false;
                    int mpin=0;
                    while(attempts>0) {
                        System.out.println("Please Enter the Pin: ");
                        mpin = sc.nextInt();
                        sc.nextLine();
                      isAuth=bank.Authentication(fromAcc,mpin);
                        if(isAuth==true)
                        {
                            System.out.println("Authentication Successful");
                            break;
                        }
                        else{
                            attempts--;
                            System.out.println("Authentication fail!! Number of attempts: "+attempts);
                        }
                    }
                    if (isAuth==false) {
                        System.out.println("Authentication Failed. Transaction cancelled.");
                        break;
                    }
                    System.out.println("Please Enter Transfer ACCNUMBER:");
                    String toAcc=sc.nextLine();
                    System.out.println("Enter Amount To Be Transfer: ");
                    double amount=sc.nextDouble();
                    sc.nextLine();
                    bank.transferFunds(fromAcc,mpin,toAcc,amount);
                    break;
                case 8:
                    System.out.println("Enter Your Account Number");
                    String acc=sc.nextLine();
                    bank.ForgotPin(acc);
                    break;
                case 9:
                    System.out.println("Thank you for using Canara Bank!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
