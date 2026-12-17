import java.util.ArrayList;
import java.util.List;

public class RentalService {
    List<Vehicle> vehicles;

    public RentalService() {
        vehicles = new ArrayList<>();
    }

    public void addVehicle(Vehicle vehicle) {
        this.vehicles.add(vehicle);
    }

    public void rentVehicle(int id) {
        Vehicle found = findVehicle(id);
        // check for availability
        if (found.isAvailable == false) {
            throw new RuntimeException("The vehicle is already rented");
        } else {
            found.isAvailable = false;
        }

    }

    public void returnVehicle(int id) {
        Vehicle found = findVehicle(id);
        // check for availability
        if (found.isAvailable == true) {
            System.out.println("Vehicle was not rented");
        } else {
            found.isAvailable = true;
        }
    }

    public Vehicle findVehicle(int id) {
        Vehicle found = this.vehicles.stream().filter(v -> v.id == id).findFirst().orElse(null);

        if (found == null) {
            throw new RuntimeException("Vehicle with id not found");
        }

        return found;
    }
}
