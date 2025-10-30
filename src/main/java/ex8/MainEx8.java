package ex8;

public class MainEx8 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno("Mariana");
        Disciplina mat = new Disciplina("Matemática");
        Disciplina port = new Disciplina("Português");

        Boletim boletim = new Boletim(aluno);
        boletim.matricular(mat);
        boletim.matricular(port);

        boletim.atribuirNota("Matemática", 8.5);
        boletim.atribuirNota("Português", 7.0);

        boletim.mostrarNotas();
    }
}
