package models;

public class Student {
    public String name;
    protected String lastName;
    private String email;

    public void setLastName(String lastName) {
        if (lastName == null) {
            System.out.println("No hay last name.");
        }
        this.lastName = lastName.trim();
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Student () {
    }

    public Student(String name, String lastName, String email) {
        this.name = name;
        this.lastName = lastName;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', lastName='" + lastName + "', email='" + email + "'}";
    }
}
