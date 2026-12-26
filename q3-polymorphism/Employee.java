// Name: Asamoah Ebenezer Adjei
// Student ID: 224784808
// Question: 3

public class Employee {
    private String name;
    private String staffId;
    private double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        if (monthlySalary < 0) {
            throw new IllegalArgumentException("Monthly salary cannot be negative.");
        }

        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double calculatePay(){
        return monthlySalary;
    }

    public String getRole(){
        return "Salaried";
    }

    @Override
    public String toString(){
        return String.format("Staff ID: %s | Name: %s | Role: %s | Pay: %.2f", getStaffId(), getName(), getRole(), calculatePay());
    }
}
