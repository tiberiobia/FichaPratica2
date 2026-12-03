package Exerc05;

public class Pessoa {
    String nome;
    int idade;
    String cidade;
    String email;
    String telemovel;

    public Pessoa(String nome, int idade, String cidade, String email, String telemovel) {
        this.nome = nome;
        this.idade = idade;
        this.cidade = cidade;
        this.email = email;
        this.telemovel = telemovel;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getCidade() {
        return cidade;
    }

    public String getEmail() {
        return email;
    }

    public String getTelemovel() {
        return telemovel;
    }

    public void exibirDetalhes() {

        System.out.println("--- Detalhes da Pessoa ---");
        System.out.println("Nome: " + this.nome);
        System.out.println("Idade: " + this.idade + " anos");
        System.out.println("Cidade: " + this.cidade);
        System.out.println("Email: " + this.email);
        System.out.println("Telemóvel: " + this.telemovel);
        System.out.println("--------------------------");

    }


}
