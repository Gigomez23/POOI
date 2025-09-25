package models;

public class EstadisticaTexto {
    private String texto;
    private int numeroPalabras;

    public EstadisticaTexto(String texto) {
        this.texto = texto;
        this.numeroPalabras = 0;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public int getNumeroPalabras() {
        return numeroPalabras;
    }

    public void setNumeroPalabras(int numeroPalabras) {
        this.numeroPalabras = numeroPalabras;
    }

    public void contarPalabras() {
        if (texto == null || texto.isEmpty()) {
            numeroPalabras = 0;
        } else {
            String[] palabras = texto.trim().split("\\s+");
            numeroPalabras = palabras.length;
        }
        System.out.println("El número de palabras en el texto es: " + this.numeroPalabras);
    }

    public void mostrarPalabrasUnicas() {
        if (texto == null || texto.isEmpty()) {
            System.out.println("No hay palabras en el texto.");
            return;
        }
        String[] palabras = texto.trim().split("\\s+");
        java.util.Map<String, Integer> contadorPalabras = new java.util.HashMap<>();
        for (String palabra : palabras) {
            String palabraLower = palabra.toLowerCase();
            contadorPalabras.put(palabraLower, contadorPalabras.getOrDefault(palabraLower, 0) + 1);
        }
        java.util.Set<String> palabrasUnicas = new java.util.HashSet<>();
        for (java.util.Map.Entry<String, Integer> entry : contadorPalabras.entrySet()) {
            if (entry.getValue() == 1) {
                palabrasUnicas.add(entry.getKey());
            }
        }
        System.out.println("Palabras únicas en el texto: " + palabrasUnicas);
    }

    public void palabraMasLargaYCorta() {
        if (texto == null || texto.isEmpty()) {
            System.out.println("No hay palabras en el texto.");
            return;
        }
        String[] palabras = texto.trim().split("\\s+");
        int maxLen = 0;
        int minLen = palabras[0].length();

        for (String palabra : palabras) {
            int len = palabra.length();
            if (len > maxLen) maxLen = len;
            if (len < minLen) minLen = len;
        }

        java.util.List<String> palabrasMasLargas = new java.util.ArrayList<>();
        java.util.List<String> palabrasMasCortas = new java.util.ArrayList<>();

        for (String palabra : palabras) {
            if (palabra.length() == maxLen && !palabrasMasLargas.contains(palabra)) {
                palabrasMasLargas.add(palabra);
            }
            if (palabra.length() == minLen && !palabrasMasCortas.contains(palabra)) {
                palabrasMasCortas.add(palabra);
            }
        }

        System.out.printf("Las palabras más largas son: %s%n", palabrasMasLargas);
        System.out.printf("Las palabras más cortas son: %s%n", palabrasMasCortas);
    }

    @Override
    public String toString() {
        return "EstadisticaTexto{" +
                "texto='" + texto + '\'' +
                ", numeroPalabras=" + numeroPalabras +
                '}';
    }
}
