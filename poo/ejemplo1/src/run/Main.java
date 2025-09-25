package run;
import models.Estudiante;

public class Main {
    public static void main(String[] args) {
        int[] edades = new int[3];

        edades[0] = 18;
        edades[1] = 19;
        edades[2] = 15;

        System.out.println(edades[0]);
        System.out.println(edades[1]);
        System.out.println(edades[2]);

        for (int i = 0; i < edades.length; i++) {
            System.out.println(edades[i]);
            if (edades[i] >= 18) {
                System.out.println("Es mayor de edad");
            } else {
                System.out.println("Es menor de edad");
            }
        }
        for(int edad : edades) {
            String msn = edad + (edad >= 18 ? " Es mayor de edad" : " Es menor de edad");
            System.out.println(msn);
        }

        Estudiante[] listado = new Estudiante[3];
        listado[0] = new Estudiante("Juan", 18);
        listado[1] = new Estudiante("Maria", 19);
        listado[2] = new Estudiante("Pedro", 15);

        for(Estudiante estudiante : listado) {
            System.out.println(estudiante);
        }

        //Listar
        public ArrayList<Estudiante> listarEstudiantes() {
            return this.listado;
    }
}
