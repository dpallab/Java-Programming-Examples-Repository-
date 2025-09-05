
public class ExceptionArithmetic {

    public static void main(String[] args)
    {

try
{
    int a=args.length;
    String arr[]=new String[a];

    if(arr[0].equals("pallab"))
    {
        System.out.println("found");
    }
    int i=50/a;
    int arr1[]={1,2};
    arr1[a]=i;
}
catch (ArithmeticException e)
{
System.out.println("This is a ArithmeticException");
}
catch(ArrayIndexOutOfBoundsException b)
{
System.out.println("This is a ArrayIndexOutOfBoundsException");
}
catch(NullPointerException ex){

System.out.println("string is empty");
 }
}
}
