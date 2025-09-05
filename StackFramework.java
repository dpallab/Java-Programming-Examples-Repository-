import java.util.*;
import java.util.Stack;    // for Stack package //
class StackFramework
{
    public static void main(String[] args)
    {
        Stack<Integer> subOb= new Stack<Integer>();
        boolean s= subOb.empty();
        System.out.println("\nStack is empty or not:- "+s);
        subOb.push(5);
        subOb.push(6);
        subOb.push(7);
        subOb.push(8);
        subOb.push(9);
        subOb.push(10);
        subOb.push(11);
        subOb.push(12);
        subOb.push(13);
        subOb.push(14);
        subOb.push(15);
        System.out.println("After push Stack Value is:- "+subOb);
        subOb.pop();
        subOb.pop();
        subOb.pop();
        subOb.pop();
        subOb.pop();
        System.out.println("After pop Stack  Value is :- "+subOb);
        System.out.println("\n");
    }
}