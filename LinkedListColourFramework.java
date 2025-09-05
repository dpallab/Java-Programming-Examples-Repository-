import java.util.*;
class LinkedListColourFramework
{
    public static void main(String[] args)
    {
        LinkedList<String>subOb=new LinkedList<String>();
        subOb.add("Red");
        subOb.add("Blue");
        subOb.add("Yellow");
        subOb.add("Orange");
        Iterator<String> I1=subOb.iterator();
        System.out.println("colour is:- ");   
        while (I1.hasNext())
        {
            String st=I1.next();
            System.out.println(st);
        }
        LinkedList<String>subOb1=new LinkedList<String>();     // new list //
        subOb1.add("pink");
        subOb1.add("Green");
        subOb.addAll(2,subOb1);                                // add all //
        Iterator<String> I2=subOb.iterator();
        System.out.println("colour changed is:- ");
        while (I2.hasNext())
        {
            String st=I2.next();
            System.out.println(st);
        }
        ListIterator<String> l1=subOb.listIterator(subOb.size());
        System.out.println("colour changed in reversed order:- ");
        while (l1.hasPrevious())
        {
            String st= l1.previous();
            System.out.println(st);
        }
    }
}
