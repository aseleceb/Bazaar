import java.util.Date;

public class Technician extends Employee {
    private boolean isSenior;

    public Technician(int personId, String name, String email, Date birthDate,
                      String phoneNo, double salary, boolean isSenior) {
        super(personId, name, email, birthDate, phoneNo, salary);
        this.isSenior = isSenior;
    }

    public boolean isSenior() { return isSenior; }
    public void setSenior(boolean senior) { isSenior = senior; }

    @Override
    public void displayInfo() {
        System.out.println("Technician ID: " + personId + ", Name: " + name +
                ", Senior: " + isSenior + ", Salary: " + salary);
    }
}