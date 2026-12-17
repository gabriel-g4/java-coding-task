public class Demo {
//    Implement a simple Vehicle Rental Management System.
//    Create an abstract class Vehicle with:
//    id;
//    brand;
//    model;
//    isAvailable.
//    Create two child classes:
//    Car — additional field numberOfDoors;
//    Motorcycle — additional field engineCapacity.
//    Create a RentalService class containing a list of Vehicle objects.
//    Implement the following methods:
//    addVehicle(Vehicle vehicle) — add a vehicle;
//    rentVehicle(int id) — rent a vehicle (make unavailable);
//    returnVehicle(int id) — return a vehicle (make available);
//    findVehicle(int id) — find a vehicle.
//    Exception handling:
//    Throw an exception if a vehicle is already rented.
//    Throw an exception if a vehicle with the specified ID does not exist.
//    Create a Demo class:
//    Add several cars and motorcycles;
//    Rent some vehicles;
//    Return a rented vehicle;
//    Try to rent an already rented vehicle and handle the exception;
//    Display the current status of all vehicles.
//    Use the Stream API to:
//    Find all available cars;
//    Find all motorcycles with an engine capacity greater than 500 cc.
//            Requirements:
//    Use encapsulation (private fields and getters/setters where appropriate).
//    Use inheritance and method overriding where appropriate.
//    Use ArrayList to store vehicles.
//    Use Java Streams for filtering.
//    Handle exceptions properly.

    public static void main(String[] args) {
        Car car1 = new Car(4, 1, "Volkswagen", "Jetta");
        Car car2 = new Car(4, 2, "Fiat", "Palio");
        Car car3 = new Car(4, 3, "Fiat", "Mobi");
        Car car4 = new Car(4, 4, "Volkswagen", "Gol");
        Car car5 = new Car(4, 5, "Volkswagen", "Jetta");

        Motorcycle mot1 = new Motorcycle(500, 6, "Volkswagen", "Jetta");
        Motorcycle mot2 = new Motorcycle(250, 7, "Volkswagen", "Jetta");
        Motorcycle mot3 = new Motorcycle(150, 8, "Volkswagen", "Jetta");
        Motorcycle mot4 = new Motorcycle(750, 9, "Volkswagen", "Jetta");
        Motorcycle mot5 = new Motorcycle(499, 10, "Volkswagen", "Jetta");

        RentalService rental = new RentalService();
        rental.addVehicle(car1);
        rental.addVehicle(car2);
        rental.addVehicle(car3);
        rental.addVehicle(car4);
        rental.addVehicle(car5);
        rental.addVehicle(mot1);
        rental.addVehicle(mot2);
        rental.addVehicle(mot3);
        rental.addVehicle(mot4);
        rental.addVehicle(mot5);

        // rental.vehicles.forEach(v -> System.out.println(v.model));

        rental.rentVehicle(1);
        rental.rentVehicle(10);

        rental.returnVehicle(1);
        //rental.rentVehicle(10);


        rental.vehicles.forEach(v -> System.out.println(v.model + " - is it available? " + v.isAvailable));

    }
}
