package ex2;

public class MainEx2 {
    public static void main(String[] args) {
        Agenda agenda = new Agenda();
        agenda.adicionarContato(new Contato("Ana", "1234-5678"));
        agenda.adicionarContato(new Contato("Bruno", "9876-5432"));
        agenda.listarContatos();

        Contato c = agenda.buscarPorNome("Bruno");
        if (c != null) {
            System.out.println("Contato encontrado: " + c.getNome() + " - " + c.getTelefone());
        }
    }
}
