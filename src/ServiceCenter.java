import java.util.*;

public class ServiceCenter {

    private ArrayList<Customer> customers = new ArrayList<>();
    private ArrayList<Vehicle> vehicles = new ArrayList<>();
    private ArrayList<Mechanic> mechanics = new ArrayList<>();
    private ArrayList<ServiceRequest> requests = new ArrayList<>();

    // Vehicle number mapped to its owner's phone number
    private HashMap<String, String> owners = new HashMap<>();

    // Initialize permanent mechanics
    ServiceCenter() {

        mechanics.add(new Mechanic(201, "Rahul Sharma"));
        mechanics.add(new Mechanic(202, "Amit Kumar"));
        mechanics.add(new Mechanic(203, "Vikas Singh"));
        mechanics.add(new Mechanic(204, "Rohit Verma"));
        mechanics.add(new Mechanic(205, "Manish Gupta"));
    }

    // Register a new customer
    void registerCustomer(String name, String phone) {

        if (name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Customer name cannot be empty."
            );
        }

        if (!phone.matches("[0-9]{10}")) {
            throw new IllegalArgumentException(
                    "Enter a valid 10-digit phone number."
            );
        }

        if (findCustomer(phone) != null) {
            throw new IllegalArgumentException(
                    "Customer already registered."
            );
        }

        Customer c = new Customer(name, phone);
        customers.add(c);

        System.out.println("Customer registered successfully.");
        c.displayCustomerDetails();
    }

    // Search customer using phone number
    Customer findCustomer(String phone) {

        for (Customer c : customers) {
            if (c.getPhoneNumber().equals(phone)) {
                return c;
            }
        }

        return null;
    }

    // Search vehicle using registration number
    Vehicle findVehicle(String vehicleNo) {

        for (Vehicle v : vehicles) {
            if (v.getVehicleNumber().equalsIgnoreCase(vehicleNo)) {
                return v;
            }
        }

        return null;
    }

    // Search mechanic using ID
    Mechanic findMechanic(int mechanicId) {

        for (Mechanic m : mechanics) {
            if (m.getMechanicId() == mechanicId) {
                return m;
            }
        }

        return null;
    }

    // Search service request using ID
    ServiceRequest findServiceRequest(int requestId) {

        for (ServiceRequest s : requests) {
            if (s.getRequestId() == requestId) {
                return s;
            }
        }

        return null;
    }

    // Register a vehicle
    void registerVehicle(Vehicle vehicle, String phone) {

        if (findCustomer(phone) == null) {
            throw new IllegalArgumentException(
                    "Customer not found. Register customer first."
            );
        }

        if (findVehicle(vehicle.getVehicleNumber()) != null) {
            throw new IllegalArgumentException(
                    "Vehicle already registered."
            );
        }

        vehicles.add(vehicle);

        owners.put(
                vehicle.getVehicleNumber().toUpperCase(),
                phone
        );

        System.out.println("Vehicle registered successfully.");
    }

    // Display vehicles belonging to a customer
    boolean displayCustomerVehicles(String phone) {

        if (findCustomer(phone) == null) {
            throw new IllegalArgumentException(
                    "Customer not found."
            );
        }

        boolean found = false;

        for (Vehicle v : vehicles) {

            String ownerPhone = owners.get(
                    v.getVehicleNumber().toUpperCase()
            );

            if (phone.equals(ownerPhone)) {
                v.displayDetails();
                System.out.println("------------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No registered vehicles found.");
        }

        return found;
    }

    // Create a service request
    void createServiceRequest(String vehicleNo, int serviceType) {

        Vehicle v = findVehicle(vehicleNo);

        if (v == null) {
            throw new IllegalArgumentException(
                    "Vehicle not registered."
            );
        }

        // Prevent multiple active requests for the same vehicle
        for (ServiceRequest s : requests) {

            if (s.getVehicle().getVehicleNumber()
                    .equalsIgnoreCase(vehicleNo)
                    && !s.getStatus().equals("Completed")) {

                throw new IllegalArgumentException(
                        "This vehicle already has an active request."
                );
            }
        }

        // Automatically retrieve the vehicle owner's details
        String phone = owners.get(
                v.getVehicleNumber().toUpperCase()
        );

        Customer c = findCustomer(phone);

        ServiceRequest s = new ServiceRequest(c, v, serviceType);

        requests.add(s);

        System.out.println("Service request created successfully.");
        System.out.println("Request ID: " + s.getRequestId());
        System.out.println("Estimated Charge: Rs. " + s.calculateCharge());
    }

    // Display available mechanics
    boolean displayAvailableMechanics() {

        boolean found = false;

        System.out.println("\nAvailable Mechanics:");

        for (Mechanic m : mechanics) {

            if (m.isAvail()) {
                System.out.println(
                        m.getMechanicId() + " - " + m.getName()
                );
                found = true;
            }
        }

        if (!found) {
            System.out.println("No mechanics available.");
        }

        return found;
    }

    // Assign a mechanic
    void assignMechanic(int requestId, int mechanicId) {

        ServiceRequest s = findServiceRequest(requestId);
        Mechanic m = findMechanic(mechanicId);

        if (s == null || m == null) {
            throw new IllegalArgumentException(
                    "Invalid request or mechanic ID."
            );
        }

        s.assignMechanic(m);
    }

    // Display pending requests
    boolean displayPendingRequests() {

        boolean found = false;

        System.out.println("\nPending Service Requests:");

        for (ServiceRequest s : requests) {

            if (s.getStatus().equals("Pending")) {
                s.displayServiceDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No pending requests.");
        }

        return found;
    }

    // Display ongoing services
    boolean displayOngoingServices() {

        boolean found = false;

        System.out.println("\nOngoing Services:");

        for (ServiceRequest s : requests) {

            if (s.getStatus().equals("In Progress")) {
                s.displayServiceDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No ongoing services.");
        }

        return found;
    }

    // Complete service and generate bill
    void completeService(int requestId) {

        ServiceRequest s = findServiceRequest(requestId);

        if (s == null) {
            throw new IllegalArgumentException(
                    "Request not found."
            );
        }

        s.completeService();
        s.generateBill();
    }

    // Display completed service history
    void viewServiceHistory(String vehicleNo) {

        if (findVehicle(vehicleNo) == null) {
            throw new IllegalArgumentException(
                    "Vehicle not registered."
            );
        }

        boolean found = false;

        for (ServiceRequest s : requests) {

            if (s.getVehicle().getVehicleNumber()
                    .equalsIgnoreCase(vehicleNo)
                    && s.getStatus().equals("Completed")) {

                s.displayServiceDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No completed service history found.");
        }
    }

    // Display all mechanics
    void displayAllMechanics() {

        for (Mechanic m : mechanics) {
            m.displayMechanicDetails();
            System.out.println("------------------------");
        }
    }

    // Display all requests
    void viewAllRequests() {

        if (requests.isEmpty()) {
            System.out.println("No service requests found.");
            return;
        }

        for (ServiceRequest s : requests) {
            s.displayServiceDetails();
        }
    }

    // Count available mechanics
    int countAvailableMechanics() {

        int count = 0;

        for (Mechanic m : mechanics) {
            if (m.isAvail()) {
                count++;
            }
        }

        return count;
    }
    void checkVehicleOwner(String vehicleNo, String phone) {

        String ownerPhone = owners.get(vehicleNo.toUpperCase());

        if (!phone.equals(ownerPhone)) {
            throw new IllegalArgumentException(
                    "This vehicle does not belong to this customer."
            );
        }
    }



    // Count active service requests
    int countActiveRequests() {

        int count = 0;

        for (ServiceRequest s : requests) {
            if (!s.getStatus().equals("Completed")) {
                count++;
            }
        }

        return count;
    }
}