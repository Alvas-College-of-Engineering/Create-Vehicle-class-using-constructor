public class Vehicle {

    int vehicleId;
    String model;
    String type;
    double price;

    // Parameterized Constructor
    Vehicle(int vehicleId, String model, String type, double price) {
        this.vehicleId = vehicleId;
        this.model = model;
        this.type = type;
        this.price = price;
    }

    // Method to return vehicle details
    public String getVehicleInfo() {

        return "Vehicle ID : " + vehicleId +
                "\nModel      : " + model +
                "\nType       : " + type +
                "\nPrice      : ₹" + price;
    }
}