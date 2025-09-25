package models;

import java.util.ArrayList;

public class RegistroEstudiantes {
    private ArrayList<Estudiante> estudiantes;
    private ArrayList<Estudiante> estudiantesConBuenaNota;

    public RegistroEstudiantes(ArrayList<Estudiante> estudiantes) {
        this.estudiantes = new ArrayList<>();
    }

    public void agregarEstudiante(Estudiante estudiante) {
        this.estudiantes.add(estudiante);
    }

    public void promediosEstudiante () {

    }
}
