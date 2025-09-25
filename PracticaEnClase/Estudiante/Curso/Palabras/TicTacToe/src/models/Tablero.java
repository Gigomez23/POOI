package models;
import models.Jugador;

public class Tablero {
    private Jugador jugador1;
    private Jugador jugador2;
    private char[][] tablero;

    public Tablero(Jugador jugador1, Jugador jugador2) {
        this.jugador1 = jugador1;
        this.jugador2 = jugador2;
        this.tablero = new char[3][3];
        inicializarTablero();
    }

    private void revisarGanador(){
        // Lógica para revisar si hay un ganador

    }
}
