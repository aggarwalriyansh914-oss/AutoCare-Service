import java.util.*;
import java.time.LocalDate;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ServiceCenter center = new ServiceCenter();

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n====================================");
            System.out.println("       AUTOCARE SERVICE PORTAL");
            System.out.println("====================================");

            System.out.println("Available Mechanics: "
                    + center.countAvailableMechanics() + "/5");

            System.out.println("Active Requests: "
                    + center.countActiveRequests());

            System.out.println("------------------------------------");

            System.out.println("1. Register Customer & Vehicle");
            System.out.println("2. Create Service Request");
            System.out.println("3. Assign Mechanic");
            System.out.println("4. View Active Services");
            System.out.println("5. Complete Service & Generate Bill");
            System.out.println("6. View Service History");
            System.out.println("7. View Mechanic Availability");
            System.out.println("8. View All Service Requests");
            System.out.println("0. Exit");

            try {

                System.out.print("\nEnter your choice: ");
                int choice = readInt();

                switch (choice) {

                    case 1:
                        registerCustomerAndVehicle();
                        break;

                    case 2: {
                        System.out.print("Enter Vehicle Number: ");
                        String number = sc.nextLine().trim().toUpperCase();

                        createRequest(number);
                        break;
                    }

                    case 3: {

                        if (!center.displayPendingRequests()) {
                            break;
                        }

                        if (!center.displayAvailableMechanics()) {
                            break;
                        }

                        System.out.print("Select Request ID: ");
                        int requestId = readInt();

                        System.out.print("Select Mechanic ID: ");
                        int mechanicId = readInt();

                        center.assignMechanic(requestId, mechanicId);
                        break;
                    }

                    case 4:

                        center.displayPendingRequests();
                        center.displayOngoingServices();
                        break;

                    case 5: {

                        if (!center.displayOngoingServices()) {
                            break;
                        }

                        System.out.print("Select Request ID: ");
                        int requestId = readInt();

                        center.completeService(requestId);
                        break;
                    }

                    case 6: {

                        System.out.print("Enter Vehicle Number: ");
                        String number = sc.nextLine().trim().toUpperCase();

                        center.viewServiceHistory(number);
                        break;
                    }

                    case 7:

                        center.displayAllMechanics();
                        break;

                    case 8:

                        center.viewAllRequests();
                        break;

                    case 0:

                        System.out.println("Thank you for using AutoCare!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }
            }

            catch (NumberFormatException e) {
                System.out.println("Error: Enter a valid number.");
            }

            catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    // Read integer input
    static int readInt() {
        return Integer.parseInt(sc.nextLine().trim());
    }

    // Register or retrieve customer and vehicle
    static void registerCustomerAndVehicle() {

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine().trim();

        Customer c = center.findCustomer(phone);

        String number;

        // New customer
        if (c == null) {

            if (!phone.matches("[0-9]{10}")) {
                throw new IllegalArgumentException(
                        "Enter a valid 10-digit phone number."
                );
            }

            System.out.println("New customer detected.");

            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine().trim();

            if (name.isEmpty()) {
                throw new IllegalArgumentException(
                        "Customer name cannot be empty."
                );
            }

            // Collect vehicle details first
            Vehicle v = inputVehicle();

            // Register customer and vehicle
            center.registerCustomer(name, phone);
            center.registerVehicle(v, phone);

            number = v.getVehicleNumber();

            System.out.println(
                    "Customer and vehicle registered successfully."
            );
        }

        // Existing customer
        else {

            System.out.println("Welcome back, " + c.getName());

            c.displayCustomerDetails();

            System.out.println("\nRegistered Vehicles:");

            boolean hasVehicles = center.displayCustomerVehicles(phone);

            if (hasVehicles) {

                System.out.println("1. Use Existing Vehicle");
                System.out.println("2. Register Another Vehicle");
                System.out.println("3. Go Back");

                System.out.print("Enter choice: ");
                int choice = readInt();

                if (choice == 1) {

                    System.out.print("Enter Vehicle Number: ");
                    number = sc.nextLine().trim().toUpperCase();

                    Vehicle v = center.findVehicle(number);

                    if (v == null) {
                        throw new IllegalArgumentException(
                                "Vehicle not found."
                        );
                    }

                    // Check vehicle ownership
                    center.checkVehicleOwner(number, phone);
                }

                else if (choice == 2) {

                    Vehicle v = inputVehicle();

                    center.registerVehicle(v, phone);

                    number = v.getVehicleNumber();
                }

                else if (choice == 3) {
                    return;
                }

                else {
                    throw new IllegalArgumentException("Invalid choice.");
                }
            }

            else {

                Vehicle v = inputVehicle();

                center.registerVehicle(v, phone);

                number = v.getVehicleNumber();
            }
        }

        // Offer immediate service request
        System.out.println("\nCreate a service request now?");
        System.out.println("1. Yes");
        System.out.println("2. No");

        System.out.print("Enter choice: ");
        int choice = readInt();

        if (choice == 1) {
            createRequest(number);
        }
        else if (choice != 2) {
            System.out.println("Invalid choice.");
        }
    }

    // Take vehicle details and create a vehicle object
    static Vehicle inputVehicle() {

        System.out.print("Enter Vehicle Number: ");
        String number = sc.nextLine().trim().toUpperCase();

        if (number.isEmpty()) {
            throw new IllegalArgumentException(
                    "Vehicle number cannot be empty."
            );
        }

        if (center.findVehicle(number) != null) {
            throw new IllegalArgumentException(
                    "Vehicle already registered."
            );
        }

        System.out.print("Enter Brand: ");
        String brand = sc.nextLine().trim();

        System.out.print("Enter Model: ");
        String model = sc.nextLine().trim();

        if (brand.isEmpty() || model.isEmpty()) {
            throw new IllegalArgumentException(
                    "Brand and model cannot be empty."
            );
        }

        System.out.print("Enter Manufacturing Year: ");
        int year = readInt();

        if (year < 1900 || year > LocalDate.now().getYear()) {
            throw new IllegalArgumentException(
                    "Invalid manufacturing year."
            );
        }

        System.out.println("1. Car");
        System.out.println("2. Bike");

        System.out.print("Select Vehicle Type: ");
        int type = readInt();

        if (type == 1) {
            return new Car(number, brand, model, year);
        }

        else if (type == 2) {
            return new Bike(number, brand, model, year);
        }

        else {
            throw new IllegalArgumentException(
                    "Invalid vehicle type."
            );
        }
    }

    // Display service options and create a request
    static void createRequest(String number) {

        Vehicle v = center.findVehicle(number);

        if (v == null) {
            throw new IllegalArgumentException(
                    "Vehicle not registered."
            );
        }

        System.out.println("\nVehicle Details:");
        v.displayDetails();

        System.out.println("\nAvailable Services:");

        System.out.println("1. General Service - Rs. "
                + v.calculateServiceCharge(1));

        System.out.println("2. Oil Replacement - Rs. "
                + v.calculateServiceCharge(2));

        System.out.println("3. Brake Service - Rs. "
                + v.calculateServiceCharge(3));

        System.out.println("4. Vehicle Washing - Rs. "
                + v.calculateServiceCharge(4));

        System.out.println("5. Full Service - Rs. "
                + v.calculateServiceCharge(5));

        System.out.print("Select Service: ");
        int serviceType = readInt();

        center.createServiceRequest(number, serviceType);
    }
}