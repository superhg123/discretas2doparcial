public class Main {

    // Algoritmo de la division, mcm, mcd, igualdad de bezout, cambio de base

    public static void main(String[] args) {
        Division div = new Division(88,76);
        div.mcd(false);
        // Primos.iniciar();
        // Primos.descomponer(479001600);

        Bezout bez = new Bezout(100000, 66356);
        bez.igualdad(true);
        
    }
}
