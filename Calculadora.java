public class Calculadora {
    private LectorExpresion lector = new LectorExpresion();
    private OperacionBasica opBasica = new OperacionBasica();
    private Consola consolaInterna;

    public void procesar(String expresion, Consola consola) {
        if (lector.validar(expresion)) {
            lector.separar(expresion);
            
            double res = opBasica.calcular(
                lector.getNumero1(), 
                lector.getOperador(), 
                lector.getNumero2()
            );
            
            consola.mostrarResultados(expresion, res);
        } else {
            consola.mostrarError("Formato incorrecto. Solo se permiten dos números (ej: 5 + 5).");
        }
    }
}