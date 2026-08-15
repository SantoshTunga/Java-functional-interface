package app.model;

public class Employee {

    Integer Id;
    String name;
    String emailId;

    public Employee()
    {
      // default constructor
    }
    public Employee(Integer id, String name, String emailId) {
        Id = id;
        this.name = name;
        this.emailId = emailId;
    }

    public void setId(Integer id) {
        Id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public Integer getId() {
        return Id;
    }

    public String getName() {
        return name;
    }

    public String getEmailId() {
        return emailId;
    }
}
