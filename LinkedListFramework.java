import java.util.*;
class LinkedListFramework
{
    public static void main(String[] args)
    {
        LinkedList<String> subOb = new LinkedList<String>();
        subOb.add("Pallab");
        subOb.add("Sayan");
        subOb.add("Bishnu");
        subOb.add("Ritam");
        // subOb.remove(0);
        subOb.removeFirst();
        Iterator<String> I1 = subOb.iterator();
        System.out.println("String is:- ");
        while (I1.hasNext())
        {
            String st = I1.next();
            System.out.println(st);
        }
        System.out.println("First element:- " + subOb.getFirst());
        System.out.println("Last element:- " + subOb.getLast());
    }
}
