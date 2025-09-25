package dao;
import models.Estudiante;

import java.util.ArrayList;

public class EstudianteDAO {
    private ArrayList<Estudiante> listado;

    public EstudianteDAO(ArrayList<Estudiante> listado) {
        this.listado = new ArrayList<>();
    }

    public void agregarEstudiante(Estudiante estudiante) {
        this.listado.add(estudiante);
    }

    public Estudiante buscarEstudiante(int id){

    }

    public void editarEstudiante(Estudiante estudiante) {
        for (Estudiante est : listado){
            if(est.getNombre().equals(estudiante.getNombre())){
                est.setEdad(estudiante.getEdad());
            }
        }
    }

    public void mostrarEstudiantes() {
        for(Estudiante estudiante : listado) {
            System.out.println(estudiante);
        }
    }

    public void eliminarEstudiante(Estudiante estudiante) {
        this.listado.remove(estudiante);
    }



}
