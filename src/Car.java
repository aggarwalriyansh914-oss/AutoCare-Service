public class Car extends Vehicle {
    Car(String vehicleNo, String brand, String model, int year) {
        super(vehicleNo, brand, model, year);
    }
    @Override
    public double calculateServiceCharge(int serviceType) {

        switch (serviceType) {
            case 1:
                return 2000.0;
            case 2:
                return 1200.0;
            case 3:
                return 1500.0;
            case 4:
                return 500.0;
            case 5:
                return 3500.0;
            default:
                throw new IllegalArgumentException(
                        "Invalid service type."
                );
        }
    }
}