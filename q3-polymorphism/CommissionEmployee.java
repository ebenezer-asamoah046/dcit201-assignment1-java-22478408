// Name: Asamoah Ebenezer Adjei
// Student ID: 224784808
// Question: 3

public class CommissionEmployee extends Employee {
    private double baseSalary;
    private double salesTotal;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId, double monthlySalary, double baseSalary, double salesTotal, double commissionRate){
        super(name, staffId, monthlySalary);
        this.baseSalary = baseSalary;
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() {
        return salesTotal;
    }



    @Override
    public double calculatePay(){
        return super.calculatePay() + (salesTotal*commissionRate);
    }

    @Override
    public String getRole(){
        return "Commission";
    }

}
