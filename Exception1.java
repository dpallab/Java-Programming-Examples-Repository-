
import java.util.Scanner;
class UserDefinedException extends Exception
{
    public UserDefinedException(String st)
    {
        // Calling constructor of parent Exception
        super(st);
    }
}
class ThrowException
{
    public static void method(int p,int l) throws UserDefinedException
    {
        switch (l)
        {
            case 1:
            if(p==1)
            {
                System.out.println("Good! The answer is correct");
            }
            else
            {
                throw new UserDefinedException("NotCorrect Exception");
            }
            break;
            case 2:
            if(p==2)
            {
                System.out.println("Good! The answer is correct");
            }
            else
            {
                throw new UserDefinedException("NotCorrect Exception");
            }
            break;
            case 3:
            if(p==3)
            {
                System.out.println("Good! The answer is correct");
            }
            else
            {
                throw new UserDefinedException("NotCorrect Exception");
            }
            break;
            case 4:
            if(p==4)
            {
                System.out.println("Good! The answer is correct");
            }
            else
            {
                throw new UserDefinedException("NotCorrect Exception");
            }
            break;
            case 5:
            if(p==5)
            {
                System.out.println("Good! The answer is correct");
            }
            else
            {
                throw new UserDefinedException("NotCorrect Exception");
            }
            break;
            default:
                System.out.println("ttttt");
            break;
        }
    }
    public static void main(String[] args)
    {
        Scanner subOb = new Scanner(System.in);
        for(int i=1; i<6; i++)
        {
            System.out.println("Answer of the "+i+"th question is:-");
            int a=subOb.nextInt();
            ThrowException th= new ThrowException();
            try
            {
                th.method(a,i);
            }
            catch(Exception e)
            {
                System.out.println(e.getMessage());
                //e.printStackTrace();
            }
        }
    }
}
