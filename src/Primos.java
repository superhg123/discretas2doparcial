import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class Primos {
    private static ArrayList<Integer> primos = new ArrayList<>();
    private Primos() {

    }

    public static void iniciar() {
        int n = 1000000000;
        boolean[] esPrimo = new boolean[n + 1];
        Arrays.fill(esPrimo, true);
        esPrimo[0] = false;
        esPrimo[1] = false;

        for (int i = 2; i * i <= n; i++) {
            if (esPrimo[i]) {
                for (int k = i * i; k <= n; k += i) {
                    esPrimo[k] = false;
                }
            }
        }

        // Imprimir
        for (int k = 0; k <= n; k++) {
            if (esPrimo[k]) primos.add(k);
        }
    }

    public static void descomponer(int num) {
        int actual = num;
        Iterator<Integer> it = primos.iterator();
        ArrayList<Integer> factores = new ArrayList<>();
        int primoSelec;
        while (it.hasNext()) {
            primoSelec = it.next();
            if(num < primoSelec) {
                factores.add(num);
                break;
            }
            while(num % primoSelec == 0) {
                factores.add(primoSelec);
                num /= primoSelec;
            }
        }
        System.out.println("Factores primos: " + factores);
    }
}
