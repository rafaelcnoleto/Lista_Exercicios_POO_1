package ex2;

public class Agenda {
    private Contato[] contatos;
    private int contadorContatos;

    public Agenda() {
        contatos = new Contato[10];
        contadorContatos = 0;
    }

    public void adicionarContato(Contato contato) {
        if (contadorContatos < contatos.length) {
            contatos[contadorContatos++] = contato;
        } else {
            System.out.println("Agenda cheia");
        }
    }

    public Contato buscarPorNome(String nome) {
        for (int i = 0; i < contadorContatos; i++) {
            if (contatos[i].getNome().equalsIgnoreCase(nome)) {
                return contatos[i];
            }
        }
        return null;
    }

    public void listarContatos() {
        for (int i = 0; i < contadorContatos; i++) {
            System.out.println(contatos[i].getNome() + " - " + contatos[i].getTelefone());
        }
    }
}