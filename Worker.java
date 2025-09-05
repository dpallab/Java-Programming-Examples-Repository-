class Worker
{
    String name;
    int salaryRate;
    int hour;;
    Worker()
    {

    }
    Worker(String name, int salaryRate)
    {
        this.name = name;
        this.salaryRate = salaryRate;
    }
}

class DailyWorker extends Worker
{
    int p;
    DailyWorker()
    {

    }
    DailyWorker(String name, int salaryRate)
    {
        super(name,salaryRate);
    }
    void comPay(int hour)
    {
        p = salaryRate * hour;
        System.out.println("salary is:- " + p);
    }
}

class Main
{
    public static void main(String[] args)
    {
        DailyWorker subOb = new DailyWorker("pallab",5);
        subOb.comPay(6);
    }
}