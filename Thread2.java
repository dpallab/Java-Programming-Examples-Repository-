import java.util.Scanner;
//main thread//
public class Thread2
{
    public static void main(String[] args) throws InterruptedException
    {
    Scanner sc= new Scanner(System.in);
    B subOb=new B();
    B subOb1=new B();
    subOb.setDaemon(true); //setDaemon
    subOb1.setDaemon(true);

    subOb1.setName("Sayan");
    subOb.setName("Pallab");
    subOb.start();  // notun thread generate korar jonno , run method ta call korte sudhu simple run method jeta thakbe seta call hoto
    subOb1.start();
    //subOb.run();// -----> ata normal run methode ka call korba.
    System.out.println("Enter your name:- ");
    sc.nextLine();
    //  try {
    //     Thread.sleep(5000);
    //  } catch (InterruptedException e) {

    //      e.printStackTrace();
    //  }
    Thread.sleep(3000);        // porar line ar kaj ta 3 second pora cholba
    System.out.println("Input request satisfied in main thread");
    }

}
class B extends Thread
{
    public void run()
    {

        while (true)
        {
         System.out.println("koley");
         System.out.println("Thread name: "+Thread.currentThread().getName());

        try
            {
                Thread.sleep(3000);
            }
        catch (InterruptedException e)
            {
                e.printStackTrace();
            }
        }

    }
}
