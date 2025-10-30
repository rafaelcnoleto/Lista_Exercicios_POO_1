package ex8;

public class Boletim {
    private Aluno aluno;
    private Disciplina[] disciplinas;
    private double[] notas;
    private int contador;

    public Boletim(Aluno aluno) {
        this.aluno = aluno;
        this.disciplinas = new Disciplina[10];
        this.notas = new double[10];
        this.contador = 0;
    }

    public void matricular(Disciplina disciplina) {
        if(contador < disciplinas.length) {
            disciplinas[contador] = disciplina;
            notas[contador] = 0;
            contador++;
        }
    }

    public void atribuirNota(String nomeDisciplina, double nota) {
        for(int i = 0; i < contador; i++) {
            if(disciplinas[i].getNome().equalsIgnoreCase(nomeDisciplina)) {
                notas[i] = nota;
                return;
            }
        }
        System.out.println("Disciplina não encontrada");
    }

    public void mostrarNotas() {
        System.out.println("Boletim do aluno: " + aluno.getNome());
        for(int i = 0; i < contador; i++) {
            System.out.println(disciplinas[i].getNome() + ": " + notas[i]);
        }
    }
}
