import java.util.Scanner;

interface Department
{
    String deptName="t";
    String deptHead="p";

    void printDeptName();
    void printDeptHead();
}

class Hostel
{
    String hostelName;
    String hostelLocation;
    int numberOfRooms;

    Hostel(String hostelName, String hostelLocation, int numberOfRooms)
    {
        this.hostelName = hostelName;
        this.hostelLocation = hostelLocation;
        this.numberOfRooms = numberOfRooms;
    }

    String getHostelName()
    {
        return hostelName;
    }

    String getHostelLocation()
    {
        return hostelLocation;
    }

    int getNumberOfRooms()
    {
        return numberOfRooms;
    }

    void printHostelDetails()
    {
        System.out.println("Hostel Name: " + hostelName);
        System.out.println("Hostel Location: " + hostelLocation);
        System.out.println("Number of Rooms: " + numberOfRooms);
    }
}

class Student extends Hostel implements Department
{
    String studentName;
    String regdNo;
    String electiveSubject;
    double avgMarks;

    Student(String studentName, String regdNo, String electiveSubject, double avgMarks, String hostelName, String hostelLocation, int numberOfRooms) {
        super(hostelName, hostelLocation, numberOfRooms);
        this.studentName = studentName;
        this.regdNo = regdNo;
        this.electiveSubject = electiveSubject;
        this.avgMarks = avgMarks;
    }

    String getStudentName()
    {
        return studentName;
    }

    String getRegdNo()
    {
        return regdNo;
    }

    String getElectiveSubject()
    {
        return electiveSubject;
    }

    double getAvgMarks()
    {
        return avgMarks;
    }

    void printStudentDetails()
    {
        System.out.println("Student Name: " + studentName);
        System.out.println("Registration Number: " + regdNo);
        System.out.println("Elective Subject: " + electiveSubject);
        System.out.println("Average Marks: " + avgMarks);
        printHostelDetails();
    }

    public void printDeptName()
    {
        System.out.println("Department Name: " + deptName);
    }

    public void printDeptHead()
    {
        System.out.println("Department Head: " + deptHead);
    }
}

class Main
{
    public static void main(String[] args)
    {
        int a=70;
        int b=80;
        int ch;
        System.out.println("1 for admit\n2 for migrate\n3 for display by registration no.\n4 for exit");
        Scanner sc1=new Scanner(System.in);
        System.out.println("Enter your choice:- ");
        ch=sc1.nextInt();
        while ((true))
        {
            switch(ch)
            {
                case 1:
                System.out.println("Admit a student:-----------");
                
                Scanner p1= new Scanner(System.in);
                System.out.println("Enter the name:- ");
                String name1=p1.nextLine();

                Scanner p2= new Scanner(System.in);
                System.out.println("Enter the Reg no:- ");
                String reg1=p2.nextLine();

                Scanner p3= new Scanner(System.in);
                System.out.println("Enter the Sub:- ");
                String sub1=p3.nextLine();

                Scanner p4= new Scanner(System.in);
                System.out.println("Enter the marks:- ");
                int marks1=p4.nextInt();

                Scanner p5= new Scanner(System.in);
                System.out.println("Enter the hostel name:- ");
                String hostel1=p5.nextLine();

                Scanner p6= new Scanner(System.in);
                System.out.println("Enter the college name:- ");
                String collegeName1=p6.nextLine();

                Scanner p7= new Scanner(System.in);
                System.out.println("Enter the room no:- ");
                int room1=p7.nextInt();

                Student subOb= new Student("name1","reg1", "sub1",marks1, "hostel1","collegeName1", room1);
                break;
                case 2:
                System.out.println("ll");
                break;
                case 3:
                Scanner r1= new Scanner(System.in);
                System.out.println("Enter the registration No:- ");
                int registration=r1.nextInt();

                if(registration==a)
                {
                    subOb.printStudentDetails();
                }
                else if(registration==b)
                {
                    //subOb.printStudentDetails();
                    System.out.println("kkkkkkk");
                }
                else
                {
                    System.out.println("wrong choice---");
                }
            }
        }
    }
}