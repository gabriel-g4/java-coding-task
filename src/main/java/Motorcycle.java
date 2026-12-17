public class Motorcycle extends Vehicle {
    int engineCapacity;

    public Motorcycle(int engineCapacity, int id, String brand, String model ) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.isAvailable = true;
        this.engineCapacity = engineCapacity;
    }
}
