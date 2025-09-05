import java.util.Locale;
class String2
{
    static String x = "Pallab loves chowmin" ;
    public static void main(String[] args)
    {
        int start = 7 ;
        int end = 12 ;
        char buf[]=new char[end -start];
        System.out.println(x);
        System.out.println(x+ " "+(6+5));   //"+" sine used in concatination //
        System.out.println("String length is : " +x.length());  // find string length//
        System.out.println("Character in the index is : "+x.charAt(0));  // in any index which character belongs in the string//
        x.getChars(7, 12, buf , 0);  // sub string show ar jono //
        System.out.println(buf);
        String s1=String.join("=","sayan","pallab","rupsha");
        System.out.println(s1);
        // String Formating //
        String name="Pallab";
        String surName="Das";
        String address="Singur";
        String friend="souvik";
        String p3=String.format("The name is %2$s, %1$s %2$s\nThe Address is %3$s\n%4$s is my friend\nHe also lives is %3$s",name,surName,address,friend);
        System.out.println(p3);
        int a=4;
        System.out.println("The integer is:- "+a);
        System.out.println("The integer is:- "+String.format("|%+20d|",a));      //Right side a 20 ta space pora 4 print korba//
        System.out.println("The integer is:- "+String.format("|%-20d|",a));      //Left side a 20 ta space pora 4 print korba//
        System.out.println("The integer is:- "+String.format("|%020d|",a));
        System.out.println(String.format("USA integer variable is |%,d|",10000000));
        System.out.println(String.format(Locale.FRANCE,"The value of the float variable in France is |%f|",10.3242342));
        System.out.println(String.format(Locale.GERMAN,"The value of the float variable in German is |%f|",1000.0));
        System.out.println(String.format(Locale.FRENCH,"The value of the integer variable in French is |%d|",10,000));
    }
}