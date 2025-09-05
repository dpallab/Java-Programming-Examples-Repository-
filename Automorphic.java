//import java.util.Scanner;
class A
{
    void auto()
    {
        boolean chk=true;
        for(int i=11; i<41; i++)
        {
            int num=i;
            System.out.println("The given number is:- "+num);
            int square=num*num;
            System.out.println("The square of a number is= "+square);
            while(num>0)
            {
                if(num%10!=square%10)
                {
                    System.out.println("This is not automorphic number!!!!!!!!!!!");
                    chk=false;
                    break;
                }
                else
                {
                    num=num/10;
                    square=square/10;
                }
            }
            if(chk==true)
            System.out.println("This is a automorphic number->->->->->");
            chk=true;
        }
    }
}
class B
{
    public static void main(String[] args)
    {
        B subOb=new B();
        subOb.auto();
    }
}