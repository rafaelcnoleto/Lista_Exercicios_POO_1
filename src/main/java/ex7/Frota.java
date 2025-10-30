package ex7;

public class Frota {
    private Motorista[] motoristas = new Motorista[10];
    private Veiculo[] veiculos = new Veiculo[10];
    private int qtdMotoristas;
    private int qtdVeiculos;

    public void adicionarMotorista(Motorista m){
        if(qtdMotoristas < motoristas.length) motoristas[qtdMotoristas++] = m;
    }

    public void adicionarVeiculo(Veiculo v){
        if(qtdVeiculos < veiculos.length) veiculos[qtdVeiculos++] = v;
    }
}

