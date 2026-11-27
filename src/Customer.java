public class Customer{
    private int customerId;
    private String name;
    private String phoneNumber;
    private static int nextId = 1001;
    Customer(String name, String phoneNumber){
        this.customerId = nextId++;
        this.name = name;
        this.phoneNumber = phoneNumber;
    }
    public int getCustomerId(){
        return customerId;
    }
    public String getName(){
        return name;
    }
    public String getPhoneNumber(){
        return phoneNumber;
    }
    void displayCustomerDetails(){
        System.out.println("Customer ID: "+customerId);
        System.out.println("Customer Name: "+name);
        System.out.println("Phone Number: "+phoneNumber);
    }
}
