package run;

import models.Student;
import models.Students;
import java.util.Scanner;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        int option;

        do {
            String input = JOptionPane.showInputDialog("Choose an option:\n1. Add Student\n2. View Students\n3. Exit");
            option = Integer.parseInt(input);
            Students students = new Students();
            Scanner entrada = new Scanner(System.in);

            switch (option) {
                case 1:
                    System.out.println("Digite el nombre del estudiante: ");
                    String name = entrada.nextLine();

                    System.out.println("Digite la edad del estudiante: ");
                    int age = entrada.nextInt();


                    Student newStudent = new Student(name, age);

                    for (int i = 0; i < 3; i++) {
                        System.out.println("Digite la nota del estudiante: ");
                        double grade = entrada.nextDouble();
                        newStudent.addGrade(grade);
                    }

                    // Assuming students is a previously defined Students object
                    // students.addStudent(newStudent);
                    students.addStudent(newStudent);
                    break;
                case 2:
                    // Function to add student

                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, "Exiting the program.");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Invalid option. Please try again.");
            }
        } while (option != 3);


        Student student1 = new Student("Gabriel", 21);
        student1.addGrade(9.0);
        student1.addGrade(9.0);
        student1.addGrade(9.5);

        Student student2 = new Student("Maria", 22);
        student2.addGrade(9.5);
        student2.addGrade(9.5);
        student2.addGrade(9.5);

        Student student3 = new Student("Juan", 23);
        student3.addGrade(7.0);
        student3.addGrade(7.5);
        student3.addGrade(7.0);

        Student student4 = new Student("Ana", 20);
        student4.addGrade(8.5);
        student4.addGrade(8.5);
        student4.addGrade(8.5);

        students.addStudent(student1);
        students.addStudent(student2);
        students.addStudent(student3);
        students.addStudent(student4);

        students.sortStudentsByAverage();

    }
}
