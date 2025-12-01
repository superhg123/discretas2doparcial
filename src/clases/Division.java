package clases;

public class Division {
    private int a;
    private int b;
    private int q;
    private int r;

    public Division(int a, int b) {
        this.a = a;
        this.b = b;
        calcular();
    }

    public void calcular() {
        this.q = a/b;
        this.r = a%b;
    }

    public int mcd(boolean rastro) {
        int num1 = a;
        int num2 = b;
        while(num2!=0) {
            int aux = num1;
            num1 = num2;
            num2 = aux%num2;
            if(rastro) System.out.println(String.format("mcd(%d, %d) =", num1, num2));
        }
        if(rastro) System.out.println(num1);
        return num1;
    }


    public int mcm() {
        return (a*b)/mcd(false);
    }

    @Override
    public String toString() {
        return String.format("%d = %d(%d) + %d", a,b,q,r);
    }


    public int getA() {
        return a;
    }

    public void setA(int a) {
        this.a = a;
    }

    public int getB() {
        return b;
    }

    public void setB(int b) {
        this.b = b;
    }

    public int getQ() {
        return q;
    }

    public void setQ(int q) {
        this.q = q;
    }

    public int getR() {
        return r;
    }

    public void setR(int r) {
        this.r = r;
    }
}