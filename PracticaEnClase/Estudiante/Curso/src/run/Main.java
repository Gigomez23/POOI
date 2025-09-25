package run;
import models.Course;

public class Main {
    public static void main(String[] args) {
        Course course = new Course("Mathematics");
        System.out.println("Course Name: " + course.getName());

        course.addStudent("Alice");
        course.addStudent("Bob");
        System.out.println("Students Enrolled: " + course.getStudents());

        course.addGrade("Alice", 85.5);
        course.addGrade("Alice", 85.0);
        course.addGrade("Alice", 85.5);
        course.addGrade("Bob", 85.0);
        course.addGrade("Bob", 25.0);
        course.addGrade("Bob", 95.0);

        course.calculateStudentAverage("Alice");
        course.calculateStudentAverage("Bob");

        course.calculateGradeAverage(0);
        course.calculateGradeAverage(1);
        course.calculateGradeAverage(2);

        course.findBestStudent();
    }
}
