// Name: Asamoah Ebenezer Adjei
// Student ID: 224784808
// Question: 2

public class VehicleTest {
    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Vehicle("GR-4578-26", 8, 45),
            new Trotro("GH-4543-26", 10, 20, "Accra-Kumasi"),
            new Taxi("ER-4383-26", 30, false),
            new IntercityBus("WD-4584-25", 20, 50, "MetroMass"),
            new VipBus("CE-3436", 35, 90, "TransitBus", true),
        };

        for (Vehicle vehicle: vehicles){
            System.out.println(vehicle.getDetails());
            System.out.println(String.format("Transport Fare: %.2f", vehicle.calculateFare(20)));
        }
        
    }
}
