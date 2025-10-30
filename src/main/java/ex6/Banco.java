package ex6;

public class Banco {
    private Cliente[] clientes;
    private Conta[] contas;
    private int qtdClientes, qtdContas;

    public Banco(int capacidade) {
        clientes = new Cliente[capacidade];
        contas = new Conta[capacidade];
        qtdClientes = qtdContas = 0;
    }
    public void adicionarCliente(Cliente c) {
        if(qtdClientes < clientes.length) clientes[qtdClientes++] = c;
    }
    public void adicionarConta(Conta c) {
        if(qtdContas < contas.length) contas[qtdContas++] = c;
    }
}