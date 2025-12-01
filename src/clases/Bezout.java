package clases;

import java.util.ArrayList;

public class Bezout {
    private Division div;
    private int d;
    private int x;
    private int y;

    public Bezout(int a, int b) {
        this.div = new Division(a,b);
        this.d = div.mcd(false);
    }

    public void igualdad(boolean rastro) {
        ArrayList<Division> eqs = new ArrayList<>();

        if(rastro) System.out.println("Encontrando maximo comun divisor:");
        eqs.add(div);
        while(eqs.getLast().getR() != 0) {
            Division last = eqs.getLast();
            if(rastro) System.out.println(last);
            eqs.add(new Division(last.getB(), last.getR()));
        }

        eqs.removeLast();

        int maxDiv = eqs.getLast().getR();

        if(rastro) System.out.println("Maximo comun divisor: " + maxDiv);
        this.d = maxDiv;
        Bezout finalBez = new Bezout(eqs.getLast().getA(), eqs.getLast().getB());
        finalBez.setD(maxDiv);
        finalBez.setX(1);
        finalBez.setY(eqs.getLast().getQ()*-1);
        if(rastro) {
            System.out.println("Iniciando ecuacion base: " + finalBez);
            System.out.println("Sustituyendo valores");
        }
        int sum = 0;
        for(int k = eqs.size() - 2; k >= 0; k--) {
            Division lastDiv = eqs.get(k);
            Bezout last = new Bezout(lastDiv.getA(), lastDiv.getB());
            last.setX(1);
            last.setY(eqs.get(k).getQ()*-1);
            last.setD(lastDiv.getR());
            if(rastro) System.out.println("Dada la ecuacion " + last);
            if(sum % 2 == 0) {
                finalBez.setX(finalBez.getX() + last.getY() * finalBez.getY());
                finalBez.setB(last.getA());
                finalBez.setY(finalBez.getY()*last.getX());
            }
            if(sum % 2 != 0) {
                finalBez.setA(last.getA());
                finalBez.setX(finalBez.getX() * last.getX());
                finalBez.setY(last.getY()*finalBez.getX() + finalBez.getY());
            }

            if(rastro) System.out.println("Se obtiene: " + finalBez);
            sum++;
            this.x =  finalBez.getX();
            this.y = finalBez.getY();
        }
        System.out.println("Ecuacion particular: " + this);
    }

    @Override
    public String toString() {
        return String.format("%d(%d) + %d(%d) = %d", this.div.getA(), this.x, this.div.getB(), this.y, this.d);
    }

    public int getA() {
        return this.div.getA();
    }

    public int getB() {
        return this.div.getB();
    }

    public int getD() {
        return d;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setA(int a) {
        this.div.setA(a);
    }

    public void setB(int b) {
        this.div.setB(b);
    }

    public void setD(int d) {
        this.d = d;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }
}