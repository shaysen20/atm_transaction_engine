import java.sql.SQLOutput;
import java.util.Scanner;

public class ConsoleUI
{
    private final ATMTerminal ATMObj;

    public ConsoleUI(ATMTerminal ATMObj)
    {
        this.ATMObj = ATMObj;
    }

    public void start()
    {
        Scanner in = new Scanner(System.in);

        outerLoop :
        while(true)
        {
            System.out.println("Welcome to the ATM Machine!\n\n");
            System.out.println("=============================");
            System.out.println("             MENU            ");
            System.out.println("=============================\n");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Funds");
            System.out.println("3. Withdraw Funds");
            System.out.println("4. Exit");

            // prompt for user input based on MENU
            System.out.println("\nChoose an option : ");
            int inputChoice = in.nextInt();
            in.nextLine(); // trainling newline



            switch (inputChoice)
            {
                case 1 :
                    ATMObj.checkBalance();
                    break;
                case 2 :
                    System.out.println("Enter funds to be deposited : ");
                    double depositFund = in.nextDouble();
                    in.nextLine(); // trailing newline
                    boolean depositSuccess = ATMObj.depositFunds(depositFund);
                    if(depositSuccess == true)
                    {
                        System.out.println("Amount deposited!");
                        System.out.println("Account Balance : " + ATMObj.getAccountBalance());
                    }
                    else
                    {
                        System.out.println("Incorrect Entry! Please try again!");
                    }
                    break;
                case 3 :
                    System.out.println("Enter funds to be withdrawn : ");
                    double withdrawFund = in.nextDouble();
                    in.nextLine(); // trailing newline
                    String withdrawalSuccess = ATMObj.withdrawFunds(withdrawFund);
                    if(withdrawalSuccess.equals("Success"))
                    {
                        System.out.println("Amount withdrawn!");
                        System.out.println("Account Balance : " + ATMObj.getAccountBalance());
                    }
                    else if(withdrawalSuccess.equals("IncorrectEntry"))
                    {
                        System.out.println("Incorrect Entry! Please try again!");
                    }
                    else
                    {
                        System.out.println("Transaction Denied : Insufficient Balance!");
                    }
                    break;
                case 4 :
                    break outerLoop;
                default:
                    System.out.println("Invalid Input! Try Again!!");
                    break;

            }


        }

        // goodbye banner
        System.out.println("Thank you for using the ATM Machine! Visit again!!");

        // closes Scanner object
        in.close();
    }
}
