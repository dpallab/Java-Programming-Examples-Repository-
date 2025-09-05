import java.util.Scanner;
class Account
{
    String accountHolderName;
    double accountNo;
    double initialAmount;
    String accountType;
    String address;
    Account()
    {

    }
    Account( String accountHolderName, double accountNo,double initialAmount)
    {
        this.accountHolderName=accountHolderName;
        this.accountNo=accountNo;
        this.initialAmount=initialAmount;
    }

    Account(String accountHolderName, double accountNo,double initialAmount,String accountType,String address)
    {
        this.accountHolderName=accountHolderName;
        this.accountNo=accountNo;
        this.initialAmount=initialAmount;
        this.accountType=accountType;
        this.address=address;
    }

    void deposit(double balance)
    {
        initialAmount=initialAmount+balance;
        System.out.println("deposited amount is:- "+balance);
        System.out.println("current amount is:- "+initialAmount);
    }
    void withdrawl(double withdrawalAmount)
    {
        if(withdrawalAmount>initialAmount)
        {
            System.out.println("Your account have not sufficient balance!!!!");
        }
        else
        {
            initialAmount=initialAmount-withdrawalAmount;
            System.out.println("current amount:- "+initialAmount);
        }
    }
    void accountDetails()
    {
        System.out.println("Account holder name:- "+accountHolderName);
        System.out.println("Account No:- "+accountNo);
        System.out.println("Account Type is:- "+accountType);
        System.out.println("Address:- "+address);
    }
}
class SubAccount
{
    public static void main(String[] args)
    {
        Account subOb= new Account("sujay Biswas",30070,100,"savings","Techno India University");
        Scanner sc= new Scanner(System.in);
        subOb.accountDetails();
        System.out.println("How many rupees you want to deposit:- ");
        double t= sc.nextInt();
        subOb.deposit(t);
        System.out.println("How many rupees you want to withdrawl:- ");
        double p= sc.nextInt();
        subOb.withdrawl(p);
    }
}