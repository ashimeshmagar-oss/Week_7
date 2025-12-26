package WEEK_7.Workshop_7;


/**
 * Write a description of class Main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Main
{
    public static void main(String[] args)
    {
        //Bank Account Scenario
        
        BankAccount B1= new BankAccount(01,"Ashimesh Magar",495969000);
        BankAccount B2= new BankAccount(02,"Jenish Magar",25500000);
        
        System.out.println("For account 01");
        B1.depositMoney();
        B1.withdrawMoney();
        B1.currentBalance();
        
        System.out.println("For account 02");
        
        B2.depositMoney();
        B2.withdrawMoney();
        B2.currentBalance();
        
    }
}