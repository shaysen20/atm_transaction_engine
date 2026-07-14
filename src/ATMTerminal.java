public class ATMTerminal
{
    private double accountBalance;

    public ATMTerminal(double startingBalance)
    {
        this.accountBalance = startingBalance;
    }

    public double getAccountBalance()
    {
        return this.accountBalance;
    }

    public void checkBalance()
    {
        System.out.println("Account Balance : " + this.getAccountBalance());
    }

    public boolean depositFunds(double depositFund)
    {
        if(depositFund <= 0)
        {
            return false;
        }
        this.accountBalance += depositFund;
        return true;
    }

    public String withdrawFunds(double withdrawFund)
    {
        if(withdrawFund <= 0)
        {
            return "IncorrectEntry";
        }
        else if(withdrawFund > this.getAccountBalance())
        {
            return "InsufficientFund";
        }
        else
        {
            this.accountBalance -= withdrawFund;
            return "Success";
        }
    }
}
