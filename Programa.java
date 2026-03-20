public class Programa {
    public static void main(String[] args) {
        Consola consola = new Consola();
        Calculadora calculadora = new Calculadora();

        String entrada = consola.leerExpresion();
        
        try {
            calculadora.procesar(entrada, consola);
        } catch (Exception e) {
            consola.mostrarError(e.getMessage());
        }
    }
}