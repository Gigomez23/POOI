package models;

public class Teacher {
    private String name;
    private Degree degree;

    public Teacher () {
    }

    public Teacher(Degree degree) {
        this.degree = degree;
    }

    public Teacher(String name, String degreeName) {
        this.name = name;
        this.degree = new Degree(degreeName);
    }

    public Teacher(String name) {
        this.name = name;
    }
}
