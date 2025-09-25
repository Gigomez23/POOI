package models;
import java.util.ArrayList;

public class Student {
    private String name;
    private int age;
    private ArrayList<Double> grades;
    public double average;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public ArrayList<Double> getGrades() {
        return grades;
    }

    public void setGrades(ArrayList<Double> grades) {
        this.grades = grades;
    }

    public double getAverage() {
        return average;
    }

    public void setAverage(double average) {
        this.average = average;
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
        this.grades = new ArrayList<>();
    }

    public void addGrade(double grade) {
        this.grades.addLast(grade);
        this.sacarPromedio();
    }

    public void sacarPromedio() {
        double avg = 0.0;
        for (Double grade : this.grades) {
            avg += grade;
        }
        this.average = avg / this.grades.size();
    }

    @Override
    public String toString() {
        return "Estudiante" +
                "nombre: " + name + ' ' +
                "Edad: " + age + ' ' +
                "Notas: " + grades + ' ' +
                "Promedio: " + average;
    }
}
