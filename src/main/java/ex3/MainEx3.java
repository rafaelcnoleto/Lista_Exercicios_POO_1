package ex3;

public class MainEx3 {
    public static void main(String[] args) {
        Pessoa p = new Pessoa("Lucas");
        Livro l = new Livro("Dom Casmurro", "Machado de Assis");
        Emprestimo e = new Emprestimo(p, l, "01/10/2025", "15/10/2025");
        e.mostrarInfo();
    }
}
