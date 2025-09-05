class vehicle
{
    int numberOfWheels;
    double speed;
    vehicle(){ }
    
    vehicle(int numberOfWheels,double speed)
    {
        this.numberOfWheels=numberOfWheels;
        this.speed=speed;
    }
    public int getNumberOfWheels()
    {
        return numberOfWheels;
    }
    public double getSpeed()
    {
        return speed;
    }
}
class Truks extends vehicle
{
    int numberOfPassenges;
    Truks(int numberOfWheels,double speed,int numberOfPassenges)
    {
        super(numberOfWheels, speed);
        this.numberOfPassenges=numberOfPassenges;
    }
    public int getNumberOfPassenges()
    {
        return numberOfPassenges;
    }
}
class Car extends vehicle
{
    double loadLimit;
    Car(int numberOfWheels,double speed,double loadLimit)
    {
        super(numberOfWheels, speed);
        this.loadLimit=loadLimit;
    }
    public double getLoadLimit()
    {
        return loadLimit;
    }
}
class Main
{
    public static void main(String[] args)
    {
        Truks subOb1=new Truks(6, 80, 2);
        System.out.println("\nFor Truks:----------");
        System.out.println("Number of wheels:- "+subOb1.getNumberOfWheels());
        System.out.println("Speed is:- "+subOb1.getSpeed()+" Km/h");
        System.out.println("Number of passenger:- "+subOb1.getNumberOfPassenges());
        Car subOb2=new Car(4, 100, 400);
        System.out.println("\nFor cars:-----------");
        System.out.println("Number of wheels:- "+subOb2.getNumberOfWheels());
        System.out.println("Speed is:- "+subOb2.getSpeed()+" Km/h");
        System.out.println("Load limit is:- "+subOb2.getLoadLimit()+" kg");
        System.out.println("\nIn Speed comparison:-------");
        if(subOb1.getSpeed()>subOb2.getSpeed())
        {
            System.out.println("Fast is truk\n");
        }
        else if (subOb1.getSpeed()==subOb2.getSpeed())
        {
            System.out.println("Speed is same\n");
        }
        else
        {
            System.out.println("Fast is car\n");
        }
    }
}