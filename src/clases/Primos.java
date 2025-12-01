package clases;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Primos {
    private static final ArrayList<Integer> primos = new ArrayList<>();
    private static boolean iniciados = false;
    private Primos() {

    }

    private static void iniciar() {
        int n = 1000000000;
        System.out.println("Iniciando busqueda de primos");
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

        for (int k = 0; k <= n; k++) {
            if (esPrimo[k]) primos.add(k);
        }
        System.out.printf("%d primos encontrados desde 1 hasta 1000000000 %n", primos.size());
        iniciados = true;
    }

    public static void nPrimos(int n, int m) {
        if(!iniciados) {
            iniciar();
        }
        for(int x = primos.indexOf(n); primos.get(x) < m; x++) {
            System.out.printf("[%d]", primos.get(x));
        }
        System.out.println();
    }

    public static void descomponer(int num) {
        if(!iniciados) {
            iniciar();
        }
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

        if(factores.contains(1)) {
            factores.remove((Integer) 1);
        }

        Map<Integer, Long> frecuencias = factores.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("Factores: " + factores);
        System.out.println("Frecuencias: " + frecuencias);
    }
}
