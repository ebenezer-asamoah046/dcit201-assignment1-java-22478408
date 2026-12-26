// Name: Asamoah Ebenezer Adjei
// Student ID: 224784808
// Question: 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] employees = {
                new Employee("Ebenezer", "2458", 2000),
                new HourlyEmployee("Deborah", "1453", 1500, 20, 170),
                new CommissionEmployee("Sarah", "3538", 500, 600, 200, 0.2),
                new Intern("Amos", "4853")
        };

        for (Employee s : employees) {
            System.out.println(s);
        }

        System.out.println("Total Payroll: " + Payroll.totalPayroll(employees));

        System.out.println(Payroll.calculateBonus(employees[0]));
        System.out.println(Payroll.calculateBonus(employees[0], 30));

        for (Employee s : employees) {
            System.out.println(Payroll.describe(s));
        }

        //Negative monthly salary
        try {
            Employee invalid = new Employee("Alex", "1001", -2000);
            System.out.println(invalid);
        } catch (IllegalArgumentException e) {
            System.out.println("Failed: " + e.getMessage());
        }

        //Negative hours worked
        try {
            Employee invalid = new HourlyEmployee("John", "1002", 0, 20, -10);
            System.out.println(invalid);
        } catch (IllegalArgumentException e) {
            System.out.println("Failed: " + e.getMessage());
        }
    }
}
