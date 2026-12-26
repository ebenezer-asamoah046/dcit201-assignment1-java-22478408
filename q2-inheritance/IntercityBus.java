// Name: Asamoah Ebenezer Adjei
// Student ID: 224784808
// Question: 2

public class IntercityBus extends Vehicle {
    private String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    @Override
    public String getDetails() {
        return String.format("%s | Company: %s", super.getDetails(), getCompany());
    }
}
