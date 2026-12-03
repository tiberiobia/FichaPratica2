package Exerc05;

public class Agenda {
    private int anoCriacao = 2025; // Começa a 2025
    private Pessoa[] listaContactos;//array q guarda objetos
    private int totalContactos = 0; // Contador de contactos adicionados

    public Agenda(int tamanho) {
        this.listaContactos = new Pessoa[tamanho];
    }

    public int getAnoCriacao() {
        return anoCriacao;
    }

    public Pessoa[] getListaContactos() {
        return listaContactos;
    }

    public void adicionarPessoa(Pessoa pessoa) {
        if (this.totalContactos < this.listaContactos.length) {
            this.listaContactos[this.totalContactos] = pessoa;
            this.totalContactos++;
            System.out.println("Contacto adicionado com sucesso!");
        } else {
            System.out.println("Erro: A agenda está cheia. Não é possível adicionar mais contactos.");
        }
    }
    public void listarContactos() {
        System.out.println("-- Contactos da Agenda --");
        for (int i = 0; i < totalContactos; i++) {
            this.listaContactos[i].exibirDetalhes();
        }
    }
    public void pesquisarContactos(String cidadePesquisa) {
        System.out.println("=== Pesquisa de Contactos em: " + cidadePesquisa + " ===");
        boolean encontrou = false;

        for (int i = 0; i < totalContactos; i++) {
            // equalsIgnoreCase ignora diferenças entre maiúsculas e minúsculas
            if (listaContactos[i].getCidade().equalsIgnoreCase(cidadePesquisa)) {
                listaContactos[i].exibirDetalhes();
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum contacto encontrado na cidade de " + cidadePesquisa + ".");
        }
        System.out.println();
    }





}

