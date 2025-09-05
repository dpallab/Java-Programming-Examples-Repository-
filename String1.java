class String1
{
    public static void main(String args[])
    {
        String s1="java";    //creating string by Java string literal  //  Heap Memory and String pool //

        char ch[]={'S','t','r','i','n','g','s'};
        String s2=new String(ch);    //converting char array to string //

        String s3=new String("JAVA");    //creating Java string by new keyword  // New instance //

        // For display //
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
    }
}