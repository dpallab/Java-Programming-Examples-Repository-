import java.util.*;
//import java.io.*;
//import java.util.Comparator;

class Student
{
    String name;
    int roll;
    int marks;

    Student(String name, int roll, int marks)
    {
        this.name = name;
        this.roll = roll;
        this.marks = marks;
    }

    public String toString()
    {
        return ("Name = " + name + "\n" + "Roll = " + roll + "\n" + "Marks = " + marks + "\n");
    }
}

class SortbyRollno implements Comparator<Student>
{
    public int compare (Student a, Student b)
    {
        return (a.roll-b.roll);
    }
}
class Sortbymarks implements Comparator<Student>
{
    public int compare (Student a, Student b)
    {
        return (a.marks-b.marks);
    }
}
class Sortbyname implements Comparator<Student>
{
    public int compare (Student a, Student b)
    {
        return (a.name .compareTo(b.name));
    }
}
 class Main
{
    public static void main(String[] args)
    {
        Student arr[] = { new Student("Rupsha", 44, 99), new Student("Souvik", 45, 96),new Student("Ritisa", 46, 90) };

        // System.out.println(Arrays.toString(arr));

        System.out.println("\n------Student Details------");
        for (int i = 0; i < arr.length; i++)
        {
            System.out.println(arr[i].toString());
        }
        Arrays.sort(arr,new SortbyRollno());

        System.out.println("------By Roll------");
        for (int i = 0; i < arr.length; i++)
        {
            System.out.println(arr[i].toString());
        }

        Arrays.sort(arr,new Sortbyname());
        System.out.println("------By Name------");
        for (int i = 0; i < arr.length; i++)
        {
            System.out.println(arr[i].toString());
        }
    }
}