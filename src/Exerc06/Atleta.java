package Exerc06;

public class Atleta {
//    nome, modalidade desportiva, altura, peso, país de origem,
//    ranking mundial (inteiro).
    private String nome;
    private String modalidade;
    private double altura;
    private double peso;
    private String pais;
    private int ranking;

    public Atleta(String nome, String modalidade, double altura, double peso, String pais, int ranking) {
        this.nome = nome;
        this.modalidade = modalidade;
        this.altura = altura;
        this.peso = peso;
        this.pais = pais;
        this.ranking = ranking;
    }


    public String getNome() {
        return nome;
    }

    public String getModalidade() {
        return modalidade;
    }

    public double getAltura() {
        return altura;
    }

    public double getPeso() {
        return peso;
    }

    public String getPais() {
        return pais;
    }

    public int getRanking() {
        return ranking;
    }

    public void exibirDetalhes() {

        System.out.println("--- Detalhes do Atleta ---");
        System.out.println("Nome: " + this.nome);
        System.out.println("Modalidade desportiva: " + this.modalidade);
        System.out.println("Altura: " + this.altura);
        System.out.println("Peso: " + this.peso);
        System.out.println("País de origem: " + this.pais);
        System.out.println("Ranking mundial: " + this.ranking);
        System.out.println("--------------------------");

    }
}
