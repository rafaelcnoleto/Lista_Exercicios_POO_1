package ex1;

public class MainEx1 {
    public static void main(String[] args) {
        Produto arroz = new Produto("Arroz", 5.0, 50);
        Produto feijao = new Produto("Feijão", 4.0, 30);

        ItemPedido item1 = new ItemPedido(arroz, 2);
        ItemPedido item2 = new ItemPedido(feijao, 3);

        Pedido pedido = new Pedido("Dinheiro");
        pedido.adicionarItem(item1);
        pedido.adicionarItem(item2);
        pedido.mostrarPedido();
    }
}
