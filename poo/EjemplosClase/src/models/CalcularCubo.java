package models;

public class CalcularCubo {
    int numero;
    float cubo;
    
    public CalcularCubo(){
    }
    
    public CalcularCubo(int numero) {
        this.numero = numero;
    }

    public float CalcularElCubo() {
        this.cubo = (float) Math.pow(numero, 3);
        return this.cubo;
    }

    @Override
    public String toString() {
        return "CalcularCubo{" +
                "numero=" + numero +
                ", cubo=" + cubo +
                '}';
    }
}
