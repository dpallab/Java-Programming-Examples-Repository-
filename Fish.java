class Fish
{
    String colour, taste;
    Fish(String colour,String taste)
    {
        this.colour=colour;
        this.taste=taste;
    }
    void Greeting()
    {
        System.out.println("I can bite you");
    }
}

class Lion extends Fish
{
    int length;
    Lion(String colour, String taste)
    {
        super(colour,taste);
    }
    void Bite()
    {
        System.out.println("Fish colour is:- "+colour);
        System.out.println("Taste is:- "+taste);
    }
    void Greeting()
    {
        System.out.println("Pallab Das is a good boy.");
    }
}

class Main
{
    public static void main(String args[])
    {
        Lion subOb= new Lion("red","nice");
        subOb.Bite();
        subOb.Greeting();
    }
}