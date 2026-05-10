// Main class for Vehicle Management System
public class VehicleManagement {
    public static void main(String[] args) {

        // Creating Vehicle objects using parameterized constructor
        Vehicle v1 = new Vehicle(101, "Honda City", "Car", 1500000);
        Vehicle v2 = new Vehicle(102, "Royal Enfield Classic", "Bike", 220000);
        Vehicle v3 = new Vehicle(103, "Tata Ace", "Truck", 650000);

        // Display vehicle information
        System.out.println("===== Vehicle Management System =====\n");

        v1.displayVehicleInfo();
        v2.displayVehicleInfo();
        v3.displayVehicleInfo();
    }
}
