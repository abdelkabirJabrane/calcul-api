package ma.enset.calcul_api.entities;


public class Nombres {
    private double a;
    private double b;

    public Nombres(double a, double b) {
        this.a = a;
        this.b = b;
    }

    public Nombres() {}

    public double getA() { return a; }
    public void setA(double a) { this.a = a; }
    public double getB() { return b; }
    public void setB(double b) { this.b = b; }
}
