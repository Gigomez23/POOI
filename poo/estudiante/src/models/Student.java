package models;

public class Student {
    //atributos
    private String firstName;
    private String lastName;
    private String major;
    private float average;

    //constructores
    public Student() {
    }

    public Student(String firstName, String lastName, String major, float average) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.major = major;
        this.average = average;
    }

    //getter y setter
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public float getAverage() {
        return average;
    }

    public void setAverage(float average) {
        this.average = average;
    }

    @Override
    public String toString() {
        return "Student{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", major='" + major + '\'' +
                ", average=" + average +
                '}';
    }
}
