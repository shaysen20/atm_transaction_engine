public class ATMTerminalTest
{
    public static void main(String[] args)
    {
        System.out.println("Firing off automated tests for ATM Terminal Engine...\n\n");

        testDepositValidAmount_ShouldIncreaseBalance();
        testWithdrawValidAmount_ShouldDecreaseBalance();

        testDepositNegativeAmount_ShouldDenyAndBlock();
        testDepositZeroAmount_ShouldDenyAndBlock();

        testWithdrawNegativeAmount_ShouldDenyAndBlock();
        testWithdrawZeroAmount_ShouldDenyAndBlock();
        testWithdrawOverdraftAmount_ShouldDenyAndBlock();

        System.out.println("\n\nAll engine state guard verification checks done!");
    }

    public static void testDepositValidAmount_ShouldIncreaseBalance()
    {
        ATMTerminal ATMObj = new ATMTerminal(1000.00);

        boolean depositSuccess = ATMObj.depositFunds(200.00);
        if(depositSuccess == true && ATMObj.getAccountBalance() == 1200.00)
        {
            System.out.println("✅ PASS: testDepositValidAmount_ShouldIncreaseBalance");
        }
        else
        {
            System.out.println("❌ FAIL: testDepositValidAmount_ShouldIncreaseBalance");
            System.exit(1);
        }

    }

    public static void testWithdrawValidAmount_ShouldDecreaseBalance()
    {
        ATMTerminal ATMObj = new ATMTerminal(1000.00);

        String withdrawalSuccess = ATMObj.withdrawFunds(300.00);
        if(withdrawalSuccess.equals("Success") && ATMObj.getAccountBalance() == 700.00)
        {
            System.out.println("✅ PASS: testWithdrawValidAmount_ShouldDecreaseBalance");
        }
        else
        {
            System.out.println("❌ FAIL: testWithdrawValidAmount_ShouldDecreaseBalance");
            System.exit(1);
        }
    }

    public static void testDepositNegativeAmount_ShouldDenyAndBlock()
    {
        ATMTerminal ATMObj = new ATMTerminal(1000.00);

        boolean depositSuccess = ATMObj.depositFunds(-200.00);
        if(depositSuccess == false && ATMObj.getAccountBalance() == 1000.00)
        {
            System.out.println("✅ PASS: testDepositNegativeAmount_ShouldDenyAndBlock");
        }
        else
        {
            System.out.println("❌ FAIL: testDepositNegativeAmount_ShouldDenyAndBlock");
            System.exit(1);
        }
    }

    public static void testDepositZeroAmount_ShouldDenyAndBlock()
    {
        ATMTerminal ATMObj = new ATMTerminal(1000.00);

        boolean depositSuccess = ATMObj.depositFunds(0.00);
        if(depositSuccess == false && ATMObj.getAccountBalance() == 1000.00)
        {
            System.out.println("✅ PASS: testDepositZeroAmount_ShouldDenyAndBlock");
        }
        else
        {
            System.out.println("❌ FAIL: testDepositZeroAmount_ShouldDenyAndBlock");
            System.exit(1);
        }
    }

    public static void testWithdrawNegativeAmount_ShouldDenyAndBlock()
    {
        ATMTerminal ATMObj = new ATMTerminal(1000.00);

        String withdrawalFailure = ATMObj.withdrawFunds(-300.00);
        if(withdrawalFailure.equals("IncorrectEntry") && ATMObj.getAccountBalance() == 1000.00)
        {
            System.out.println("✅ PASS: testWithdrawNegativeAmount_ShouldDenyAndBlock");
        }
        else
        {
            System.out.println("❌ FAIL: testWithdrawNegativeAmount_ShouldDenyAndBlock");
            System.exit(1);
        }
    }

    public static void testWithdrawZeroAmount_ShouldDenyAndBlock()
    {
        ATMTerminal ATMObj = new ATMTerminal(1000.00);

        String withdrawalFailure = ATMObj.withdrawFunds(0.00);
        if(withdrawalFailure.equals("IncorrectEntry") && ATMObj.getAccountBalance() == 1000.00)
        {
            System.out.println("✅ PASS: testWithdrawZeroAmount_ShouldDenyAndBlock");
        }
        else
        {
            System.out.println("❌ FAIL: testWithdrawZeroAmount_ShouldDenyAndBlock");
            System.exit(1);
        }
    }

    public static void testWithdrawOverdraftAmount_ShouldDenyAndBlock()
    {
        ATMTerminal ATMObj = new ATMTerminal(1000.00);

        String withdrawalFailure = ATMObj.withdrawFunds(5000.00);
        if(withdrawalFailure.equals("InsufficientFund") && ATMObj.getAccountBalance() == 1000.00)
        {
            System.out.println("✅ PASS: testWithdrawOverdraftAmount_ShouldDenyAndBlock");
        }
        else
        {
            System.out.println("❌ FAIL: testWithdrawOverdraftAmount_ShouldDenyAndBlock");
            System.exit(1);
        }
    }
}
