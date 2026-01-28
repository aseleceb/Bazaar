import java.util.Date;

public class Admin extends Person {
    private String password;

    public Admin(int personId, String name, String email, Date birthDate,
                 String phoneNo, String password) {
        super(personId, name, email, birthDate, phoneNo);
        this.password = password;
    }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    @Override
    public void displayInfo() {
        System.out.println("Admin ID: " + personId + ", Name: " + name + ", Email: " + email);
    }

    public boolean validatePassword(String inputPassword) {
        return this.password.equals(inputPassword);
    }
}