// Name: Asamoah Ebenezer Adjei
// Student ID: 224784808
// Question: 2


public class Vehicle {
    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;
    public static final double RATE_PER_KM = 1.50;

    public Vehicle(String registrationNumber, int capacity, double baseFare){
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public final String getRegistrationNumber(){
        return registrationNumber;
    }

    public int getCapacity(){
        return capacity;
    }

    public double calculateFare(double km){
        return baseFare + RATE_PER_KM * km;
    }

    public String getDetails(){
        return String.format("Reg: %s | Capacity: %d", getRegistrationNumber(), getCapacity());
    }


}
