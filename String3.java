class String3
{
    public static void main(String[] args)
    {
        String s1= "Hello";
        String s2="Hello";
        String s3= new String("Hello");
        System.out.println(s1 == s2);
        System.out.println(s1 == s3);
        System.out.println(s1.charAt(4));

        String s = "Pallab loves sweet Souvik";
        int start = 7;
        int end = 18;
        char buf[] = new char[end+1 - start];
        s.getChars(start, end, buf, 1);
        System.out.println(buf);
        String s4="heLlo";

        System.out.println(s1.equals(s3));
        System.out.println(s1.equals(s4));
        System.out.println(s1.equalsIgnoreCase(s4));

        System.out.println( "\"Pallab loves delicious chowmin\" starts with \"loves\" = "+s.endsWith("chowmin"));
        System.out.println(s.compareTo(s4));
    }
}