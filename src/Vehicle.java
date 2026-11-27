public abstract class Vehicle {
    private String vehicleNo;
    private String brand;
    private String model;
    private int year;
    Vehicle(String vehicleNo, String brand, String model, int year){
        this.vehicleNo = vehicleNo;
        this.brand = brand;
        this.model = model;
        this.year = year;
    }
    String getVehicleNumber(){
        return vehicleNo;
    }
    String getBrand(){
        return brand;
    }
    String getModel(){
        return model;
    }
    int getYear(){
        return year;
    }
    void displayDetails() {
        System.out.println("Vehicle Number: " + vehicleNo);
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }
    public abstract double calculateServiceCharge(int serviceType);
}