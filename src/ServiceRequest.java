import java.time.LocalDate;

public class ServiceRequest {

    private static int nextId = 3001;

    private int requestId;
    private Customer customer;
    private Vehicle vehicle;
    private Mechanic mechanic;
    private int serviceType;
    private String status;
    private LocalDate serviceDate;
    private double charge;

    ServiceRequest(Customer customer, Vehicle vehicle, int serviceType) {

        this.customer = customer;
        this.vehicle = vehicle;
        this.serviceType = serviceType;

        this.charge = vehicle.calculateServiceCharge(serviceType);
        this.requestId = nextId++;

        this.mechanic = null;
        this.status = "Pending";
        this.serviceDate = LocalDate.now();
    }

    int getRequestId() {
        return requestId;
    }

    Customer getCustomer() {
        return customer;
    }

    Vehicle getVehicle() {
        return vehicle;
    }

    Mechanic getMechanic() {
        return mechanic;
    }

    String getStatus() {
        return status;
    }

    String getServiceName() {

        switch (serviceType) {
            case 1:
                return "General Service";

            case 2:
                return "Oil Replacement";

            case 3:
                return "Brake Service";

            case 4:
                return "Vehicle Washing";

            case 5:
                return "Full Service";

            default:
                return "Unknown Service";
        }
    }

    double calculateCharge() {
        return charge;
    }

    // Assign an available mechanic
    void assignMechanic(Mechanic mechanic) {

        if (!status.equals("Pending")) {
            throw new IllegalArgumentException(
                    "Request is not pending."
            );
        }

        if (mechanic == null || !mechanic.isAvail()) {
            throw new IllegalArgumentException(
                    "Mechanic is not available."
            );
        }

        this.mechanic = mechanic;
        mechanic.setAvail(false);
        status = "In Progress";

        System.out.println("Mechanic assigned successfully.");
    }

    // Complete the servicing
    void completeService() {

        if (!status.equals("In Progress")) {
            throw new IllegalArgumentException(
                    "Service is not in progress."
            );
        }

        status = "Completed";
        mechanic.setAvail(true);

        System.out.println("Service completed successfully.");
    }

    // Display request details
    void displayServiceDetails() {

        System.out.println("Request ID: " + requestId);
        System.out.println("Date: " + serviceDate);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Vehicle: " + vehicle.getVehicleNumber());
        System.out.println("Service: " + getServiceName());
        System.out.println("Status: " + status);

        if (mechanic == null) {
            System.out.println("Mechanic: Not Assigned");
        }
        else {
            System.out.println("Mechanic: " + mechanic.getName());
        }

        System.out.println("Service Charge: Rs. " + calculateCharge());
        System.out.println("--------------------------------");
    }

    // Generate final bill
    void generateBill() {

        if (!status.equals("Completed")) {
            throw new IllegalArgumentException(
                    "Service is not completed yet."
            );
        }

        System.out.println("\n================================");
        System.out.println("       AUTOCARE SERVICE BILL");
        System.out.println("================================");

        System.out.println("Bill Number: " + requestId);
        System.out.println("Bill Date: " + LocalDate.now());
        System.out.println("Service Date: " + serviceDate);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Phone: " + customer.getPhoneNumber());
        System.out.println("Vehicle No: " + vehicle.getVehicleNumber());
        System.out.println("Brand: " + vehicle.getBrand());
        System.out.println("Model: " + vehicle.getModel());
        System.out.println("Mechanic: " + mechanic.getName());

        System.out.println("--------------------------------");
        System.out.println("Service: " + getServiceName());
        System.out.println("Total Amount: Rs. " + calculateCharge());
        System.out.println("Status: Completed");
        System.out.println("--------------------------------");
        System.out.println("Thank you for choosing AutoCare!");
        System.out.println("================================");
    }
}