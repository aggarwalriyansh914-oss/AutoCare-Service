public class Bike extends Vehicle {
    Bike(String vehicleNo, String brand, String model, int year){
        super(vehicleNo, brand, model, year);
    }
    @Override
    public double calculateServiceCharge(int serviceType){
        switch (serviceType) {
            case 1:
                return 500.0;
            case 2:
                return 350.0;
            case 3:
                return 400.0;
            case 4:
                return 150.0;
            case 5:
                return 1200.0;
            default:
                throw new IllegalArgumentException(
                        "Invalid service type."
                );
        }
    }
}