class Employees
{
    private int salary;
    private String name,address,jobtitel;
    int getSalary()
    {
        return salary;
    }
    String getName()
    {
        return name;
    }
    Employees(int salary, String name, String address, String jobtitel)
    {
        this.salary=salary;
        this.name=name;
        this.address=address;
        this.jobtitel=jobtitel;
    }
    double Bonuses()
    {
        return 0.0;
    }
}
class Manager extends Employees
{
    Manager(int salary,String name,String address, String jobtitel)
    {
        super( salary, name,address, jobtitel);
    }
    double Bonuses()
    {
        return getSalary()*0.1;
    }
}
class Developer extends Employees
{
    Developer(int salary,String name,String address, String jobtitel)
    {
        super( salary, name,address, jobtitel);
    }
    double Bonuses()
    {
        return getSalary()*0.2;
    }
}
class Programmer extends Employees
{
    Programmer(int salary,String name,String address, String jobtitel)
    {
        super(salary, name,address, jobtitel);
    }
    double Bonuses()
    {
        return getSalary()*0.3;
    }
}
class Main
{
    public static void main(String[] args)
    {
        Manager subOb= new Manager(7000,"Souvik","Telipukur","Manager");
        System.out.println("Whole details of Souvik koley:- "+subOb.Bonuses());
        System.out.println("The employee name:- "+subOb.getName());
    }
}