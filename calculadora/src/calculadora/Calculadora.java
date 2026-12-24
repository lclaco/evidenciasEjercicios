package calculadora;

/** Calculadora entera de consola. */
public class Calculadora {
    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Uso: Calculadora <entero> <suma|resta|multiplicar|dividir> <entero>");
            return;
        }
        try {
            int n1 = Integer.parseInt(args[0]);
            int n2 = Integer.parseInt(args[2]);
            int resultado;
            switch (args[1]) {
                case "suma": resultado = sumar(n1, n2); break;
                case "resta": resultado = restar(n1, n2); break;
                case "multiplicar": resultado = Math.multiplyExact(n1, n2); break;
                case "dividir":
                    if (n2 == 0 || (n1 == Integer.MIN_VALUE && n2 == -1))
                        throw new ArithmeticException();
                    resultado = n1 / n2;
                    break;
                default: System.out.println("Operación no reconocida"); return;
            }
            System.out.println("El resultado es " + resultado);
        } catch (NumberFormatException e) {
            System.out.println("Ambos operandos deben ser enteros válidos");
        } catch (ArithmeticException e) {
            System.out.println("Operación fuera de rango o división por cero");
        }
    }
    public static int sumar(int numero1, int numero2) { return Math.addExact(numero1, numero2); }
    public static int restar(int numero1, int numero2) { return Math.subtractExact(numero1, numero2); }
}
