import java.util.*;
public class QueueFramework
{
    public static void main(String[] args)
    {
        Queue<String>subOb=new PriorityQueue<String>();
        subOb.add("Pallab");
        subOb.add("Sayan");
        subOb.add("Bishnu");
        subOb.add("Ritam");
        subOb.poll();
        Iterator<String> I1=subOb.iterator();
        System.out.println("String is:- ");
        while (I1.hasNext())
        {
            String st=I1.next();
            System.out.println(st);
        }
    }
}
