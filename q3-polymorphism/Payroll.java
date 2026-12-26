// Name: Asamoah Ebenezer Adjei
// Student ID: 224784808
// Question: 3

public class Payroll {
    
    public static double totalPayroll(Employee[] staff){
        double total = 0;
        for (Employee s: staff){
            total += s.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e){
        return calculateBonus(e, 10);
    }

    public static double calculateBonus(Employee e, double percent){
        return (percent/100) * e.calculatePay();
    }

    public static String describe(Employee e){
        if (e instanceof HourlyEmployee hourly){
            return "Hours worked: " + hourly.getHoursWorked();
        }
        else if (e instanceof CommissionEmployee commission) {
            return "Sales Total: " + commission.getSalesTotal();
        }
        else{
            return "Fixed amount";
        }
    }
}
