package programa;

import clases.Base;
import clases.Bezout;
import clases.Division;
import clases.Primos;

import java.util.Scanner;

public class Controlador {
    public static void algDiv() {
        System.out.println("Obtencion de la ecuacion de la division de la forma a = bq + r");
        System.out.print("Ingrese el valor de a = ");
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        System.out.print("Ingrese el valor de b = ");
        int b = scanner.nextInt();
        Division division = new Division(a,b);
        System.out.println(division + "\n");
    }

    public static void mcd() {
        System.out.println("Obtencion del maximo comun divisor dados dos numeros");
        System.out.print("Ingrese el valor del primer numero: a = ");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.print("Ingrese el valor del segundo numero: b = ");
        int b = sc.nextInt();
        System.out.println("Desea visualizar el proceso completo [0/1]");
        int opc = sc.nextInt();
        Division division = new Division(a,b);
        System.out.println("Maximo comun divisor: " + division.mcd(true));
    }

    public static void mcm() {
        System.out.println("Obtencion del minimo comun multiplo dados dos numeros");
        System.out.print("Ingrese el valor del primer numero: a = ");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.print("Ingrese el valor del segundo numero: b = ");
        int b = sc.nextInt();
        Division division = new Division(a,b);
        System.out.println("Minimo comun multiplo: " + division.mcm());
    }

    public static void igualdadBezout() {
        System.out.println("Igualdad de bezout de la forma: ax + by = d");
        System.out.print("Ingrese el de a = ");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        System.out.print("Ingrese el valor de b = ");
        int b = sc.nextInt();
        System.out.println("Desea visualizar el proceso completo [0/1]");
        int opc = sc.nextInt();
        Bezout bezout = new Bezout(a,b);
        bezout.igualdad(opc == 1);
    }

    public static void base10aN() throws Exception {
        System.out.println("Cambio de un numero en base decimal a base N (2-16)");
        System.out.print("Ingrese la base de la conversion: base = ");
        Scanner sc = new Scanner(System.in);
        int base = sc.nextInt();
        if(base < 2 || base > 16) {
            throw new Exception("");
        }
        System.out.print("Ingrese el numero a convertir: num = ");
        int num = sc.nextInt();
        System.out.printf("%d = (%s)%d %n", num, Base.cambiarBase(num, base) , base);
    }

    public static void baseNa10() throws Exception{
        System.out.println("Cambio de un numero en base N a decimal");
        System.out.print("Ingrese la base en la que se encuentra el numero: n = ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n < 2 || n > 16) {
            throw new Exception("");
        }

        System.out.print("Ingrese el numero a convertir: num = ");
        String num = sc.next();
        System.out.printf("(%s)%d = %s%n", num, n, Base.cambiarADecimal(num, n));
    }

    public static void primosDeNaM() {
        System.out.println("Encontrar los primos en un intervalo de n a m");
        System.out.print("Determine el principio del intervalo: n = ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.print("Determine el final del intervalo: m = ");
        int m = sc.nextInt();
        System.out.println("Primos: ");
        Primos.nPrimos(n,m);
    }

    public static void factoresPrimos() {
        System.out.println("Descomposicion de un numero en sus factores primos");
        System.out.print("Ingrese el numero a descomponer: num = ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        Primos.descomponer(num);
    }
}
