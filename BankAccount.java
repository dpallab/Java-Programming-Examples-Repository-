import java.util.Scanner;    //util package for scaning user input//
class BankAccount
{
    int x;
    int balance;
    int d=0;
    void deposit()
    {
    System.out.println("How much rupees you want to deposite your bank account:-");
    try (Scanner sc = new Scanner(System.in))
    {
        balance=sc.nextInt();
    }
        d=d+balance;
        System.out.println("The balance is:- "+d);
    }

    void withdraw()
    {
        int p;
        System.out.print("You want to withdraw this balance:- ");
        try (Scanner sc = new Scanner(System.in))
        {
            p=sc.nextInt();
        }
        if(d<p)
        {
            System.out.println("Your bank account have not sufficient balance");
            //breake;
            System.exit(0);
        }
        else
        {
        x=d-p;
        System.out.println("The current balance is:- "+x);
        balance=x;
        }
    }
}
class SavingsAccount extends BankAccount
{
    void withdraw()
    {
        int p;
        System.out.println("You want to withdraw this balance:- ");
        Scanner sc = new Scanner(System.in);
        p=sc.nextInt();
     if(balance-p<100)
     {
        System.out.println("\nYou can't withdraw any balance from your Account");
        // breake;
        System.exit(0);
     }
    else
        {

            //System.out.println("\nYou can withdraw balance from your Account");
             balance=balance-p;
             System.out.println("The current balance is:- "+balance);

        }
    }
}

class main
{
    public static void main(String args[])
    {
        BankAccount subOb=new BankAccount();
        SavingsAccount subOb1=new SavingsAccount();

       while(true) //subOb.deposit();
        {
        subOb1.deposit();
        subOb.withdraw();
        subOb1.withdraw(); //methode overrides//
        // subOb.withdraw();
        }

    }
}