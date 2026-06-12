
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in  = new Scanner(System.in);

        char action;
        double balance = 0;

        int pin = 1234;
        String history = "";

        System.out.println("ENTER YOUR FOUR DIGIT PIN");
        int enterPin = in.nextInt();
        if (enterPin != pin) {
            System.out.println("INVALID PIN");
            System.exit(0);
        }else
            System.out.println("CORRECT PIN");

    do {
        System.out.println("~~~~ATM MENU~~~~");
        System.out.println("1, Check Balance\n" +
                "2, Deposit\n" +
                "3, Withdraw\n" +
                "4, History\n" +
                "5, Exit");

        int choice = in.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Current Balance: " + balance);
                break;
            case 2:
                while(true) {
                    System.out.print("Enter Amount: ");
                    double amountDep = in.nextDouble();
                    if (amountDep < 0) {
                        System.out.println("Invalid Amount");
                        continue;
                    }
                    balance += amountDep;
                    System.out.println(amountDep + " Deposited");

                    history += "Deposited: " + amountDep + "\n";


                    break;
                }
                break;


            case 3:
                while(true) {
                    System.out.print("Enter Amount: ");
                    double amount = in.nextDouble();
                    if (amount > balance) {
                        System.out.println("Insufficient Balance");
                        continue;
                    } else if (amount < 0) {
                        System.out.println("Invalid Amount");
                        continue;
                    } else {
                        balance -= amount;
                        System.out.println("withdraw successful!");
                        System.out.println(amount + " Withdrawn");
                        System.out.println("Balance: " + balance);
                    }
                    history += "Withdrawn: " + amount + "\n";

                    break;
                }
                break;
            case 4:
                System.out.println("Transaction History");
                if(history.isEmpty()){
                    System.out.println("No Transactions Found");
                }else{
                    System.out.println(history);
                }
                break;

            case 5:
                System.exit(0);
                break;
            default:
                System.out.println("Invalid Choice");


        }
        System.out.println("Do you want to reuse this ATM (y/n)");
        action = in.next().charAt(0);
    }while (action == 'y');
    }
}