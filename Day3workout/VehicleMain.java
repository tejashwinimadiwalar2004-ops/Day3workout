// Base class
class Vehicle {
    String brand;

    // Constructor 1
    Vehicle() {
        brand = "Unknown";
    }

    // Constructor 2 (Overloading)
    Vehicle(String brand) {
        this.brand = brand;
    }

    void startEngine() {
        System.out.println("Vehicle engine starting...");
    }
}

// Car class
class Car extends Vehicle {

    Car(String brand) {
        super(brand);
    }

    @Override
    void startEngine() {
        System.out.println("Car engine starts with a key.");
    }
}

// Bike class
class Bike extends Vehicle {

    Bike(String brand) {
        super(brand);
    }

    @Override
    void startEngine() {
        System.out.println("Bike engine starts with a kick.");
    }
}

// Main class
public class VehicleMain {
    public static void main(String[] args) {

        Vehicle v1 = new Car("Hyundai");
        Vehicle v2 = new Bike("Honda");

        v1.startEngine();
        v2.startEngine();
    }
}
