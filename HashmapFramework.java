import java.util.*;
import java.util.HashMap;     // Package for Hash Map //
class HashmapFramework
{
    public static void main(String[] args)
    {
        HashMap<Integer,Integer> subOb=new HashMap<Integer,Integer>();
        subOb.put(1,10);
        subOb.put(2,20);
        subOb.put(3,30);
        subOb.put(4,40);
        System.out.println("Hash map is:- "+subOb);
        System.out.println("value of any key:- "+ subOb.get(2));

        /*subOb.remove(3);
        System.out.println("After remove the hash map is:- "+subOb);
        subOb.clear();
        System.out.println("No value is avalible in this map after all clear:- "+subOb);*/

        for(Integer i:subOb.keySet())              //iteration by for each loop//
        {
            System.out.println(i+"=" +subOb.get(i));
        }

        System.out.println("Key print by foreach loop");
        for (Integer i : subOb.keySet())
        {
            System.out.println(i);
        }

        System.out.println("value print by foreach loop");
        for (Integer i : subOb.values())
        {
            System.out.println(i);
        }

        System.out.println("Value searching by key:------");
        int key=5;
        if (subOb.containsKey(key))
        {
            System.out.println("Value of the key:- "+subOb.get(key));
        }
        else
        {
            System.out.println("Search key not found!!!!!");
        }

        System.out.println("Direct value searching by the value:------");
        int val=20;
        if (subOb.containsValue(val))
        {
            System.out.println("Value is:- "+val);
        }
        else
        {
            System.out.println("value not found!!!!!");
        }
    }
}
