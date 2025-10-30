package ex7;

public class MainEx7 {
    public static void main(String[] args) {
        Frota frota = new Frota();

        Motorista m1 = new Motorista("Carlos", "123456789");
        frota.adicionarMotorista(m1);

        Veiculo v1 = new Veiculo("Ford Ka", "ABC-1234", 2019);
        frota.adicionarVeiculo(v1);

        System.out.println("Motorista: " + m1.getNome());
        System.out.println("Veículo: " + v1.getModelo() + ", Placa: " + v1.getPlaca());
    }
}
