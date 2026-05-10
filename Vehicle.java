// Vehicle class with parameterized constructor
class Vehicle {
    // Attributes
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

    // Method to display vehicle details
    void displayVehicleInfo() {
        System.out.println("Vehicle ID   : " + vehicleId);
        System.out.println("Model        : " + model);
        System.out.println("Type         : " + type);
        System.out.println("Price        : ₹" + price);
        System.out.println("-----------------------------");
    }
}
