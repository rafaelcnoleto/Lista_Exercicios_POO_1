package ex5;

public class Quadrado extends FiguraGeometrica {
    private double lado;
    public Quadrado(double lado) { this.lado = lado; }
    public double calcularArea() { return lado * lado; }
}
