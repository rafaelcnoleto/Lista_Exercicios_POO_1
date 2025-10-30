package ex3;

public class Emprestimo {
    private Pessoa pessoa;
    private Livro livro;
    private String dataEmprestimo;
    private String dataDevolucao;

    public Emprestimo(Pessoa pessoa, Livro livro, String dataEmprestimo, String dataDevolucao) {
        this.pessoa = pessoa;
        this.livro = livro;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = dataDevolucao;
    }

    public void mostrarInfo() {
        System.out.println("Livro: " + livro.getTitulo() + " - Autor: " + livro.getAutor());
        System.out.println("Emprestado para: " + pessoa.getNome());
        System.out.println("Data empréstimo: " + dataEmprestimo);
        System.out.println("Data devolução: " + dataDevolucao);
    }
}
