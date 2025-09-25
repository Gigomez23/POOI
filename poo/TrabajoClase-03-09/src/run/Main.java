package run;
import models.Estudiante;

public class Main {
    public static void main(String[] arg) {
        Estudiante ejemplo1 = new Estudiante("Gabriel", 21);
        ejemplo1.agregarNota(95.0);
        ejemplo1.agregarNota(90.0);
        ejemplo1.agregarNota(85.0);

        ejemplo1.sacarPromedio();
    }
}
