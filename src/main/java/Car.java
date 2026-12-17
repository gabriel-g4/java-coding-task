public class Car extends Vehicle {
    int numberOfDoors;

    public Car(int numberOfDoors, int id, String brand, String model) {
        this.numberOfDoors = numberOfDoors;
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.isAvailable = true;
    }
}
