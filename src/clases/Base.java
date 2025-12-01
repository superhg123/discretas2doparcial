package clases;

public class Base {
    private static final char[] numer = {'0','1','2','3','4','5','6','7','8','9','A','B','C','D','E','F'};
    private static final String strNumer = "0123456789ABCDEF";
    public static String cambiarBase(int num, int base) {
        if(confirmarBase(base)) {
            return "clases.Base invalida";
        }
        int numOp = num;
        int expMayor = (int) (Math.log(num) / Math.log(base)); // log b (num)
        StringBuilder builder = new StringBuilder();
        for(int i = expMayor; i >= 0; i--) {
            int digito = (int) (numOp / Math.pow(base, i));
            builder.append(numer[digito]);
            numOp -= (int) (digito * Math.pow(base,i));
        }
        return builder.toString();
    }

    public static String cambiarADecimal(String strNum, int base) {
        if(confirmarBase(base)) {
            return "clases.Base invalida";
        }
        int numFinal = 0;
        for(int x = strNum.length() - 1; x >= 0; x--) {
            // System.out.printf("Dado el caracter %c en la posicion %d a la potencia %f se obtiene %d%n", strNum.charAt(x),x, Math.pow(base, strNum.length() - x - 1), strNumer.indexOf(strNum.charAt(x)) * (int) (Math.pow(base, strNum.length() - x - 1)));
            numFinal += strNumer.indexOf(strNum.charAt(x)) * (int) (Math.pow(base, strNum.length() - x - 1));
        }
        return String.valueOf(numFinal);
    }

    private static boolean confirmarBase(int base) {
        return base < 2 || base > 16;
    }
}
