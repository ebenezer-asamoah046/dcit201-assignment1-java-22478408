// Name: Asamoah Ebenezer Adjei
// Student ID: 224784808
// Question: 2

public class Trotro extends Vehicle{
    private String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route){
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    @Override
    public double calculateFare(double km){
        return baseFare + 0.80 * km;
    }

    @Override
    public String getDetails(){
        return String.format("%s | Route: %s", super.getDetails(), route);
    }
}
