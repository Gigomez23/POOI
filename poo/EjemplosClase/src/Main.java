import java.util.Scanner;
import models.CalcularCubo;
import models.EsMultiplo;
import models.LectorFrase;

public class Main {
    public static void main(String[] args) {

        String frase;
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese la frase: ");
        frase = sc.nextLine();
        LectorFrase l = new LectorFrase(frase);
        l.analizarFrase();

    }

    public int entradaCubo() {
        Scanner entrada = new Scanner(System.in);
        int userInput;
        userInput = entrada.nextInt();

        if (userInput % 3 != 0) {
            System.out.println("El numero no es multiplo de 3");
            return 0;
        } else {
            return userInput;
        }
    }

    public int entradaNumero() {
        Scanner entrada = new Scanner(System.in);
        int userInput;
        System.out.print("Ingresa un numero: ");
        userInput = entrada.nextInt();
        return userInput;
    }

}
