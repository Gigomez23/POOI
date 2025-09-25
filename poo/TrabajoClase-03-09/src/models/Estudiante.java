package models;
import java.util.ArrayList;

public class Estudiante {
    private String nombre;
    private int edad;
    private ArrayList<Double> notas;
    public double promedio;

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public ArrayList<Double> getNotas() {
        return notas;
    }

    public void setNotas(ArrayList<Double> notas) {
        this.notas = notas;
    }

    public Estudiante() {
    }

    public Estudiante(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
        this.notas = new ArrayList<>();
    }

    public void agregarNota(double nota) {
        this.notas.addLast(nota);
    }

    public void sacarPromedio() {
        double promedio = 0.0;
        for (Double nota : notas) {
            promedio += nota;
        }
        this.promedio = promedio / notas.size();
        System.out.printf("El promedio del estudiante es: " + this.promedio);
    }

    @Override
    public String toString() {
        return "Estudiante{" +
                "nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", notas=" + notas +
                '}';
    }
}
