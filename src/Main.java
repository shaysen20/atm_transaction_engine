public class Main
{
    public static void main(String[] args)
    {
        ATMTerminal ATMObj = new ATMTerminal(1000.00);
        ConsoleUI UI = new ConsoleUI(ATMObj);
        UI.start();
    }
}
