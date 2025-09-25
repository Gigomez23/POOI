package run;
import models.EstadisticaTexto;

public class Main {
    public static void main(String[] args) {
        EstadisticaTexto estadistica = new EstadisticaTexto("El estudio estudio es interesante.     ");
        estadistica.contarPalabras();
        estadistica.mostrarPalabrasUnicas();
        estadistica.palabraMasLargaYCorta();
    }
}
