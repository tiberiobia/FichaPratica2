package Exerc05;

public class Main {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa("Ana Silva", 28, "Porto", "ana.silva@email.pt", "912345678");
        Pessoa p2 = new Pessoa("Bruno Costa", 34, "Lisboa", "bruno.costa@email.pt", "923456789");
        Pessoa p3 = new Pessoa("Carla Martins", 22, "Porto", "carla.m@email.pt", "934567890");
        Pessoa p4 = new Pessoa("Diogo Ferreira", 41, "Coimbra", "diogo.f@email.pt", "965678901");

        Agenda minhaAgenda = new Agenda(4);

        minhaAgenda.adicionarPessoa(p1);
        minhaAgenda.adicionarPessoa(p2);

        minhaAgenda.listarContactos();

        minhaAgenda.adicionarPessoa(p3);
        minhaAgenda.adicionarPessoa(p4);

        minhaAgenda.listarContactos();

        minhaAgenda.pesquisarContactos("lisboa");


    }
}
