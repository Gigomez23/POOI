package models;

import java.util.ArrayList;


public class Course {
    private String name;
    private ArrayList<String> students;
    private ArrayList<ArrayList<Double>> grades;

    public Course(String name) {
        this.name = name;
        this.students = new ArrayList<>();
        this.grades = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<String> getStudents() {
        return students;
    }

    public void setStudents(ArrayList<String> students) {
        this.students = students;
    }

    public ArrayList<ArrayList<Double>> getGrades() {
        return grades;
    }

    public void setGrades(ArrayList<ArrayList<Double>> grades) {
        this.grades = grades;
    }

    public void addStudent(String studentName) {
        this.students.add(studentName);
        this.grades.add(new ArrayList<>());
    }

    public void addGrade(String studentName, double grade) {
        int index = this.students.indexOf(studentName);
        if (index != -1) {
            this.grades.get(index).add(grade);
        } else {
            System.out.println("Student not found in the course.");
        }
    }

    public void calculateStudentAverage(String studentName) {
        int index = this.students.indexOf(studentName);
        if (index != -1) {
            ArrayList<Double> studentGrades = this.grades.get(index);
            double sum = 0.0;
            for (Double grade : studentGrades) {
                sum += grade;
            }
            double average = studentGrades.size() > 0 ? sum / studentGrades.size() : 0.0;
            System.out.printf("El promedio para %s es: %.2f%n", studentName, average);
        } else {
            System.out.println("No se encontro el estudiante en este curso.");
        }
    }

    public void calculateGradeAverage(int gradeIndex) {
        double sum = 0.0;
        int count = 0;
        for (ArrayList<Double> studentGrades : this.grades) {
            if (gradeIndex < studentGrades.size()) {
                sum += studentGrades.get(gradeIndex);
                count++;
            }
        }
        double average = count > 0 ? sum / count : 0.0;
        System.out.printf("El promedio para la evaluacion %d es: %.2f%n", gradeIndex + 1, average);
    }

    public void findBestStudent() {
        String bestStudent = null;
        double highestAverage = -1.0;

        for (int i = 0; i < students.size(); i++) {
            ArrayList<Double> studentGrades = grades.get(i);
            double sum = 0.0;
            for (Double grade : studentGrades) {
                sum += grade;
            }
            double average = studentGrades.size() > 0 ? sum / studentGrades.size() : 0.0;

            if (average > highestAverage) {
                highestAverage = average;
                bestStudent = students.get(i);
            }
        }

        if (bestStudent != null) {
            System.out.printf("El mejor estudiante es %s con un promedio de %.2f%n", bestStudent, highestAverage);
        } else {
            System.out.println("No hay estudiantes en el curso.");
        }
    }

    @Override
    public String toString() {
        return "Course{" +
                "name='" + name + '\'' +
                ", students=" + students +
                ", grades=" + grades +
                '}';
    }
}
