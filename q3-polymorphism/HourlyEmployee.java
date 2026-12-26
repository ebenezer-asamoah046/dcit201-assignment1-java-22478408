// Name: Asamoah Ebenezer Adjei
// Student ID: 224784808
// Question: 3

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double monthlySalary,
            double hourlyRate, double hoursWorked) {
        super(name, staffId, monthlySalary);

        if (hourlyRate < 0) {
            throw new IllegalArgumentException("Hourly rate cannot be negative.");
        }

        if (hoursWorked < 0) {
            throw new IllegalArgumentException("Hours worked cannot be negative.");
        }

        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    

    public double getHoursWorked() {
        return hoursWorked;
    }



    @Override
    public double calculatePay(){
        if(hoursWorked <= 160){
            return  hourlyRate * hoursWorked;
        }
        else{
            double extraHours = hoursWorked - 160;
            return 160 * hourlyRate + (1.5 * hourlyRate * extraHours);
        }  
    }

    @Override
        public String getRole(){
            return "Hourly";
        }
}
