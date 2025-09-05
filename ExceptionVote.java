import java.io.FileNotFoundException;
public class ExceptionVote
{
    //function to check if person is eligible to vote or not
    public static void validate(int age) throws FileNotFoundException
    {
        if(age<18)
        {
            //throw Arithmetic exception if not eligible to vote
            throw new FileNotFoundException("Person is not eligible to vote");
        }
        else
        {
            System.out.println("Person is eligible to vote!!");
        }
    }
    //main method
    public static void main(String args[])
    {
        //ThrowException1 th= new ThrowException1();
        //calling the function
        try
        {
            validate(13);
        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
        System.out.println("rest of the code...");
  }
}