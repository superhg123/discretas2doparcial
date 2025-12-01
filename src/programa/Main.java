package programa;

import java.util.Scanner;
import static programa.Controlador.*;

public class Main {

    // Algoritmo de la division, mcm, mcd, igualdad de bezout, cambio de base

    public static void main(String[] args) {
        System.out.println("Bienvenido a los temas de discretas del segundo parcial");
        boolean fin = false;
        while (!fin) {
            System.out.println(acomodarOpciones("Escoja alguna de las siguientes opciones",
                    "1.- Algoritmo de la division",
                    "2.- Obtener mcd",
                    "3.- Obtener mcm",
                    "4.- Obtener igualdad de bezout",
                    "5.- Cambio de base decimal a base n",
                    "6.- Cambio de base n a decimal",
                    "7.- Obtener primos desde n hasta m",
                    "8.- Descomponer en factores primos",
                    "9.- Salir"));
            Scanner sc = new Scanner(System.in);
            try {
                int opc = sc.nextInt();
                switch (opc) {
                    case 1 -> algDiv();
                    case 2 -> mcd();
                    case 3 -> mcm();
                    case 4 -> igualdadBezout();
                    case 5 -> base10aN();
                    case 6 -> baseNa10();
                    case 7 -> primosDeNaM();
                    case 8 -> factoresPrimos();
                    case 9 -> fin = true;
                }
            } catch (Exception ex) {
                System.out.println("Ingrese los datos correctos");
            }
        }
    }

    public static String acomodarOpciones(String... opciones) {
        StringBuilder builder = new StringBuilder();
        for(String x : opciones) {
            builder.append(x + '\n');
        }
        return builder.toString();
    }
}
