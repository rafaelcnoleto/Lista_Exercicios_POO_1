package ex6;

public class MainEx6 {
    public static void main(String[] args) {
        Banco banco = new Banco(5);
        Cliente c1 = new Cliente("João");
        banco.adicionarCliente(c1);
        Conta conta1 = new Conta(c1, 1000);
        banco.adicionarConta(conta1);

        conta1.depositar(500);
        if (conta1.sacar(200))
            System.out.println("Saque realizado! Saldo: " + conta1.getSaldo());
        else
            System.out.println("Saldo insuficiente!");
    }
}
