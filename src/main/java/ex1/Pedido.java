package ex1;

public class Pedido {
    private ItemPedido[] itens;
    private int contadorItens;
    private String formaPagamento;

    public Pedido(String formaPagamento) {
        this.itens = new ItemPedido[10]; // máximo 10 itens no pedido
        this.contadorItens = 0;
        this.formaPagamento = formaPagamento;
    }

    public void adicionarItem(ItemPedido item) {
        if (contadorItens < 10) {
            itens[contadorItens++] = item;
        } else {
            System.out.println("Pedido cheio!");
        }
    }

    public double calcularTotal() {
        double total = 0;
        for (int i = 0; i < contadorItens; i++) {
            total += itens[i].calcularSubtotal();
        }
        return total;
    }

    public void mostrarPedido() {
        System.out.println("Forma de pagamento: " + formaPagamento);
        for (int i = 0; i < contadorItens; i++) {
            System.out.println(itens[i].getQuantidade() + "x " + itens[i].getProduto().getNome() +
                    " @ R$" + itens[i].getProduto().getPreco());
        }
        System.out.println("Total: R$ " + calcularTotal());
    }
}
