import java.util.Scanner;
class ExceptionAge2
{
    void validate(int age, String name) throws UserDefinedException
    {
        if(age>45)
        {
            throw new UserDefinedException("Too Older");
        }
        else if(age<20)
        {
            throw new UserDefinedException("Too Younger");
        }
        else
        {
            System.out.println("Name is:- "+name);
            System.out.println("Eligible");
        }
    }
    //main method
    public static void main(String args[])
    {
        ExceptionAge2 th=new ExceptionAge2();
        try
        {
            Scanner subOb = new Scanner(System.in);
            Scanner subOb1 = new Scanner(System.in);
            System.out.println("Enter Age of The Emplyee:- ");
            int a=subOb.nextInt();
            System.out.println("Enter The Name of The Employee:- ");
            String t=subOb1.nextLine();
            th.validate(a,t);
        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
}