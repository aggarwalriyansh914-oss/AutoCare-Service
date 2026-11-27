public class Mechanic{
    private int mechanicId;
    private String name;
    private boolean avail;

    Mechanic(int mechanicId, String name){
        this.mechanicId = mechanicId;
        this.name = name;
        this.avail = true;
    }
    int getMechanicId(){
        return mechanicId;
    }
    String getName(){
        return name;
    }
    boolean isAvail(){
        return avail;
    }
    void setAvail(boolean avail){
        this.avail = avail;
    }
    void displayMechanicDetails(){
        System.out.println("Mechanic ID: " + mechanicId);
        System.out.println("Mechanic Name: " + name);

        if(avail){
            System.out.println("Status: Available");
        }
        else{
            System.out.println("Status: Busy");
        }
    }
}
