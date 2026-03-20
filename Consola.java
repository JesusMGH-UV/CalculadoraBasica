import java.util.Scanner;

public class Consola {
    private Scanner scanner = new Scanner(System.in);

    public String leerExpresion() {
        System.out.print("Ingresa la operación: ");
        return scanner.nextLine();
    }

    public void mostrarResultados(String expresionOriginal, double resultado) {
        System.out.println(expresionOriginal + " = " + resultado);
    }

    public void mostrarError(String mensaje) {
        System.err.println("Error: " + mensaje);
    }
}