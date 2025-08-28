//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Persona persona = new Persona();

        persona.nombre = "Gabriel Gomez";
        persona.edad = 21;

        System.out.println(persona.mostrarDatos());
    }
}