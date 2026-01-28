import java.util.Date;

public abstract class Person {
    protected int personId;
    protected String name;
    protected String email;
    protected Date birthDate;
    protected String phoneNo;

    public Person(int personId, String name, String email, Date birthDate, String phoneNo) {
        this.personId = personId;
        this.name = name;
        this.email = email;
        this.birthDate = birthDate;
        this.phoneNo = phoneNo;
    }

    public int getPersonId() { return personId; }
    public void setPersonId(int personId) { this.personId = personId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }

    public String getPhoneNo() { return phoneNo; }
    public void setPhoneNo(String phoneNo) { this.phoneNo = phoneNo; }

    public abstract void displayInfo();
}