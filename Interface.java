interface Bike
{
    int speed=6;
    void showSpeed();
    void calculateDistance();
}
interface Cycle
{
    String colour="red";
    void showColour();
    void calculateDistance();
}
class HybrideVehicle implements Bike,Cycle
{
    int p=8;
    public void showSpeed()
    {
        System.out.println("Speed is:- "+speed);
    }
    public void calculateDistance()
    {
        System.out.println("Distance is:- "+p);
    }
    public void showColour()
    {
        System.out.println("Colour is:- "+colour);
    }
}
class Main
{
    public static void main(String[] args)
    {
        HybrideVehicle subOb= new HybrideVehicle();
        subOb.calculateDistance();
        subOb.showSpeed();    // for bike
        subOb.showColour();   // for cycle
    }
}




