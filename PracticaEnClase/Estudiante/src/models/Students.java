package models;
import java.util.ArrayList;

public class Students {
    private ArrayList<Student> StudentsList;
    private ArrayList<Student> BStudentsList;

    public Students() {
        this.StudentsList = new ArrayList<>();
        this.BStudentsList = new ArrayList<>();
    }

    public ArrayList<Student> getStudentsList() {
        return StudentsList;
    }

    public void setStudentsList(ArrayList<Student> studentsList) {
        StudentsList = studentsList;
    }

    public ArrayList<Student> getBStudentsList() {
        return BStudentsList;
    }

    public void addStudent(Student student) {
        this.StudentsList.add(student);
    }

    public void setBStudentsList(ArrayList<Student> BStudentsList) {
        this.BStudentsList = BStudentsList;
    }

    public void sortStudentsByAverage() {
        for (Student student : StudentsList) {
            if (student.average >= 8.0) {
                BStudentsList.add(student);
            }
        }
        System.out.println("Estudiantes con promedio mayor o igual a 8.0:");
        for (Student student : BStudentsList) {
            System.out.println(student);
        }
    }

    @Override
    public String toString() {
        return "Estudiantes" +
                "Estudiantes: " + StudentsList +
                "Estudiantes con nota mayor a 8: " + BStudentsList +
                '}';
    }
}
