import java.util.Date;

public class Employee extends Person {
    protected double salary;

    public Employee(int personId, String name, String email, Date birthDate, String phoneNo, double salary) {
        super(personId, name, email, birthDate, phoneNo);
        this.salary = salary;
    }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public void displayInfo() {
        System.out.println("Employee ID: " + personId + ", Name: " + name + ", Salary: " + salary);
    }
}