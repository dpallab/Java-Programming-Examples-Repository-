// Superclass
class Animal {
    private String name;

    // Constructor of the superclass
    public Animal(String name) {
        this.name = name;
        System.out.println("Animal constructor called. Name: " + name);
    }

    // Method to display the name
    public void display() {
        System.out.println("Animal Name: " + name);
    }
}

// Subclass
class Dog extends Animal {
    private String breed;

    // Constructor of the subclass
    public Dog(String name, String breed) {
        // Call the superclass constructor
        super(name);
        this.breed = breed;
        System.out.println("Dog constructor called. Breed: " + breed);
    }

    // Method to display dog details
    public void displayDetails() {
        display(); // Call the superclass method
        System.out.println("Dog Breed: " + breed);
    }
}

// Main class
public class SuperConstructorExample {
    public static void main(String[] args) {
        // Create an object of the Dog class
        Dog dog = new Dog("Buddy", "Golden Retriever");

        // Display dog details
        dog.displayDetails();
    }
}