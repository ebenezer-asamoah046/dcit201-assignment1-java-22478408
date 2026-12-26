// Name: Asamoah Ebenezer Adjei
// Student ID: 224784808
// Question: 2

public class Taxi extends Vehicle {
    private boolean airConditioned;

    public Taxi(String registrationNumber, double baseFare, boolean airConditioned) {
        super(registrationNumber, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        if (airConditioned) {
            return super.calculateFare(km) * 1.2;

        } else {
            return super.calculateFare(km);
        }
    }

    @Override
    public String getDetails() {
        return String.format("%s | A/C: %s", super.getDetails(), airConditioned ? "Yes" : "No");
    }
}
