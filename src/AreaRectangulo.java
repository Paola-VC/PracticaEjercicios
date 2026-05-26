import java.util.Scanner;

public class AreaRectangulo {
    public static void main(String[] args)
    {

        //instancia de la clase Scanner
        Scanner entrada = new Scanner(System.in);

        double B, A, Resultado;

        //captura de datos

        System.out.println("Escriba la base del rectángulo");
        B = entrada.nextDouble();

        System.out.println("Escriba la altura del rectángulo");
        A = entrada.nextDouble();

        //operar el resultado
        Resultado = B * A;

        //mostrar el resultado
        System.out.println("");
        System.out.println("El área del Rectángulo es: " + Resultado);
    }
}



