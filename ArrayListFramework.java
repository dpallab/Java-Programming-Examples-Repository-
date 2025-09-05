import java.util.*;
//import java.util.Comparator;
class Student
{
    String name;
    double marks;
    int roll;
    Student()      // Default constructor //
    {

    }

    Student(String name, double marks, int roll)
    {
        this.name = name;
        this.marks = marks;
        this.roll = roll;
    }
}

class SortByRollNo implements Comparator<Student>
{
    public int compare (Student a, Student b)
    {
        return (a.roll-b.roll);
    }
}

class ArrayListFramework
{
    public static void main(String[] args)
    {
        Student s1 = new Student("Sayan", 90, 3070);
        Student s2 = new Student("Pallab", 95, 3071);
        Student s3 = new Student("Rupsha", 80, 3072);
        Student s5 = new Student("Arkodip", 85, 3073);
        Student s6 = new Student("Puspa", 81, 30724);


        ArrayList<Student> subOb1 = new ArrayList<Student>();       // Create a ArrayList object //
        subOb1.add(s1);
        subOb1.add(s2);
        subOb1.add(s3);


        Iterator<Student> ob = subOb1.iterator();         // creating the iterator object
        System.out.println("\nDetails:-------\n");
        while (ob.hasNext())
        {
            Student st = ob.next();
            System.out.println("Name:- " + st.name + ",   " + "Marks:- " + st.marks + ",   " + "Roll:- " + st.roll);
        }

        System.out.println("\nChanged Details:-------\n");
        Student s4 = new Student("Souvik", 91, 3073);
        subOb1.set(1, s4);
        Iterator<Student> ob1 = subOb1.iterator();     //New  itearator create
        //ob = subOb1.iterator();                      // Reinitialize the iterator //
        while (ob1.hasNext())
        {
            Student st = ob1.next();
            System.out.println("Name:- " + st.name + ",   " + "Marks:- " + st.marks + ",   " + "Roll:- " + st.roll);
        }

        subOb1.remove(1);
        System.out.println("\nRemove Object:--------\n");
        Iterator<Student> ob2 = subOb1.iterator();
        while (ob2.hasNext())
        {
            Student st = ob2.next();
            System.out.println("Name:- " + st.name + ",   " + "Marks:- " + st.marks + ",   " + "Roll:- " + st.roll);
        }

        /*System.out.println("\nClear Object:--------\n");
        subOb1.clear();
        Iterator<Student> ob3 = subOb1.iterator();
        if(subOb1.size()!=0)
        {
            while (ob2.hasNext())
            {
                Student st = ob3.next();
                System.out.println("Name:- " + st.name + ",   " + "Marks:- " + st.marks + ",   " + "Roll:- " + st.roll);
            }
        }
        else
        {
            System.out.println("There is a no object present");
        }*/

        System.out.println("\nSort By roll:--------\n");
        subOb1.sort( new SortByRollNo());
        Iterator<Student> ob4 = subOb1.iterator();
        while (ob4.hasNext())
        {
            Student st = ob4.next();
            System.out.println("Name:- " + st.name + ",   " + "Marks:- " + st.marks + ",   " + "Roll:- " + st.roll);
        }

        System.out.println("\nAdd a new array List:----------\n");
        ArrayList<Student> subOb2= new ArrayList<Student>();
        subOb2.add(s5);
        subOb2.add(s6);
        subOb1.addAll(subOb2);
        Iterator<Student> ob5 = subOb1.iterator();
        while (ob5.hasNext())
        {
            Student st = ob5.next();
            System.out.println("Name:- " + st.name + ",   " + "Marks:- " + st.marks + ",   " + "Roll:- " + st.roll);
        }
    }
}
