package ex4;

public class MainEx4 {
    public static void main(String[] args) {
        Pessoa avoPai = new Pessoa("João", 70, null, null);
        Pessoa avoMae = new Pessoa("Maria", 68, null, null);
        Pessoa pai = new Pessoa("Carlos", 45, avoPai, avoMae);
        Pessoa mae = new Pessoa("Ana", 43, null, null);
        Pessoa filho = new Pessoa("Pedro", 20, pai, mae);

        filho.mostrarArvore();
    }
}
