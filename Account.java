class Account
{
    double balance=1000.00;
    synchronized double withdraw(double withdrawalAmount)
    {
        System.out.println("Withdrawal process started");
        System.out.println("Before withdrawal balance is : "+balance);

        while(balance<withdrawalAmount)
        {
            System.out.println("Sorry!! Insufficient balance");
            try
            {
                wait();
            }
            catch (Exception e)
            {
                e.printStackTrace();
            }
        }
        balance=balance-withdrawalAmount;
        System.out.println("After withdrawal balance is "+balance);
        return balance;
    }

    synchronized double deposit(double depositAmount)
    {
        System.out.println("Deposit process started");
        System.out.println("Before deposit balance is : "+balance);
        balance=balance+depositAmount;
        System.out.println("After deposit balance is "+balance);
        notify();
        return balance;
    }
}
public class Account
{
    public static void main(String[] args)
    {
        BAccount acc=new BAccount();
        new Thread(){
            public void run()
            {
                acc.withdraw(15000);
            }
        }.start();

        new Thread()
        {
            public void run()
            {
                acc.deposit(10000);
                try
                {
                    Thread.sleep(5000);
                }
                catch (InterruptedException e)
                {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
                acc.deposit(5000);
            }
        }.start();
    }
}