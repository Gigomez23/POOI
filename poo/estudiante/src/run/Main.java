package run;

import models.Student;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Sesion 2, Miercoles," +
        " 27 de agosto de 2024");
        //variables primitivas
        int numero = 0;
        int Numero = 1;
        int numer0 = 2;
        System.out.println("" + numero);
        System.out.println("" + Numero);
        System.out.println("" + numer0);

        float salario = 100000.10f; /* es necesario poner el f al final para que no se crashee trabajando con floats */
        System.out.println("C$" + salario);

        double promedio = salario*0.5;
        System.out.println("Promedio: C$" + promedio);

        String carrera = "Ingenieria en Sistemas de la Informacion";
        System.out.printf("%s", carrera);

        JOptionPane.showMessageDialog(null,carrera);

        //Crear y manipular una clase
        Student estudiante = new Student("Gabriel", "Gonzalez",
                "Ingenieria en Sistemas de la Informacion", 95.5f);
        estudiante.setLastName("Gomez"); //modifica el apellido

        System.out.println("\nEstudiante: " + estudiante);
    }
}
