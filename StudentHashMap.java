import java.util.*;
import java.util.HashMap;
class StudentHashMap
{
    public static void main(String[] args)
    {
        HashMap<String,Integer> ob=new HashMap<String,Integer>();
        ob.put("Sayan",100);
        ob.put("Pallab",2);
        ob.put("Rahul",30);
        ob.put("Subham",40);
        System.out.println("Student Hash Map is:- "+ob);

        for(String i : ob.keySet())
        {
            ob.compute(i,(Key,Value)->Value*50/100);
        }
        System.out.println("New1:- "+ob);

        ob.compute("Souvik",(Key,Value)->100);
        System.out.println("New2:- "+ob);

        ob.computeIfAbsent("Rupsha",(Key)->500);     //Map a rupsha na thakla rupsha insert kora daba  , thakla change korba na//
        System.out.println("New3:- "+ob);

        ob.computeIfPresent("Rupsha",(Key,Value)->1000);   //Map a rupsha thakla rupsha over write kora daba  ,  na thakla insert korba na//
        System.out.println("New4:- "+ob);
    }
}