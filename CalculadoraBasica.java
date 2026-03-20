import java.util.Scanner;

public class CalculadoraBasica {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa la operación: ");
        
        try {
            double num1 = scanner.nextDouble();
            String operador = scanner.next();
            double num2 = scanner.nextDouble();

            double resultado = 0;
            boolean operacionValida = true;

            switch (operador) {
                case "+":
                    resultado = num1 + num2;
                    break;
                case "-":
                    resultado = num1 - num2;
                    break;
                case "*":
                    resultado = num1 * num2;
                    break;
                case "/":
                    if (num2 != 0) {
                        resultado = num1 / num2;
                    } else {
                        System.out.println("Error: No se puede dividir entre cero.");
                        operacionValida = false;
                    }
                    break;
                default:
                    System.out.println("Error: Operador no reconocido. Usa +, -, * o /.");
                    operacionValida = false;
            }

            if (operacionValida) {
                System.out.println(num1 + " " + operador + " " + num2 + " = " + resultado);
            }

        } catch (Exception e) {
            System.out.println("Error: Formato de entrada no válido. Asegúrate de usar: [número] [operador] [número]");
        } finally {
            scanner.close();
        }
    }
}