package models;

public class EsMultiplo {
    int numero;

    public EsMultiplo(){
    }

    public EsMultiplo(int numero) {
        this.numero = numero;
    }

    public void evaluarMultipo(){
        if (this.numero % 4 == 0 && this.numero % 8 == 0){
            System.out.println("El numero " + this.numero + " es multiplo de 4 y 8");
        } else {
            System.out.println("El numero " + this.numero + " no es multiplo de 4 y 8");
        }
    }
}
