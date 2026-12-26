// Name: Asamoah Ebenezer Adjei
// Student ID: 22478408
// Question: 3

public class Intern extends Employee {
    public Intern(String name, String staffId){
        super(name, staffId, 1200);
    }

    @Override
    public String getRole(){
        return "Intern";
    }
}
