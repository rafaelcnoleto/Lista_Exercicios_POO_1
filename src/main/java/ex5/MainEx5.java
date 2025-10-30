package ex5;

public class MainEx5 {
    public static void main(String[] args) {
        FiguraGeometrica[] figuras = new FiguraGeometrica[4];
        figuras[0] = new Quadrado(4);
        figuras[1] = new Retangulo(3, 5);
        figuras[2] = new Triangulo(4, 2);
        figuras[3] = new Circulo(3);

        for(FiguraGeometrica f : figuras) {
            System.out.println("Área: " + f.calcularArea());
        }
    }
}
