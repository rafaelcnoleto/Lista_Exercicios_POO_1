package ex5;

public class Circulo extends FiguraGeometrica {
    private double raio;
    public Circulo(double raio) { this.raio = raio; }
    public double calcularArea() { return Math.PI * raio * raio; }
}
