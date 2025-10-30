package ex6;

public class Conta {
    private Cliente cliente;
    private double saldo;

    public Conta(Cliente cliente, double saldoInicial) {
        this.cliente = cliente;
        this.saldo = saldoInicial;
    }
    public void depositar(double valor) { saldo += valor; }
    public boolean sacar(double valor) {
        if(valor <= saldo) {
            saldo -= valor;
            return true;
        }
        return false;
    }
    public double getSaldo() { return saldo; }
    public Cliente getCliente() { return cliente; }
}
