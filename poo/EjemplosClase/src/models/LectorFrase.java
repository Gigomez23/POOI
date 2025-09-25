package models;

public class LectorFrase {
    String Frase;
    
    public LectorFrase() {
    }

    public LectorFrase(String frase) {
        Frase = frase;
    }

    public void analizarFrase() {
        int contadorDePalabras = 1;

        for (int i = 0; i < Frase.length(); i++) {
            if (Frase.charAt(i) == ' ') {
                contadorDePalabras++;
            }
        }
        System.out.printf("Se encontraron " + contadorDePalabras + " palabras");
    }
}
