package run;
import models.Student;
import models.Teacher;
import models.Course;

public class Main {
    public static void main(String[] args) {
        Student student = new Student();

        Teacher teacher = new Teacher("John Doe");
        Course course = new Course("Mathematics", teacher);


    }
}
