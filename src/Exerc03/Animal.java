package Exerc03;

import java.util.Arrays;

public class Animal {
    private String nome;
    private String especie;
    private String paisOrigem;
    private double peso; // em Kg
    private String[] alimentacao;
    private ClasseReinoAnimal classeReinoAnimal;

    public Animal(String nome, String especie, String paisOrigem, double peso, String[] alimentacao, ClasseReinoAnimal classeReinoAnimal) {
        this.nome = nome;
        this.especie = especie;
        this.paisOrigem = paisOrigem;
        this.peso = peso;
        this.alimentacao = alimentacao;
        this.classeReinoAnimal = classeReinoAnimal;
    }

    public String getNome() {
        return nome;
    }

    public String getEspecie() {
        return especie;
    }

    public String getPaisOrigem() {
        return paisOrigem;
    }

    public double getPeso() {
        return peso;
    }

    public String[] getAlimentacao() {
        return alimentacao;
    }

    public ClasseReinoAnimal getClasseReinoAnimal() {
        return classeReinoAnimal;
    }

    public void fazerBarulho(){
        switch (this.classeReinoAnimal){
            case MAMIFERO:
                System.out.println("Tinoninoni");
                break;
            case ANFIBIO:
                System.out.println("Brrrrrr");
                break;
            case AVE:
                System.out.println("Kwak Kwak");
                break;
            case PEIXE:
                System.out.println("Blub Blub Splash");
                break;
            case REPTIL:
                System.out.println("Pssssss");
                break;
            default:
                System.out.println("Som desconhecido");
                break;
        }

    }
    public void comer(String alimento, double pesoAlimentoGramas) {
        boolean gostaDoAlimento = false;

        // alimento consta no array de alimentação
        for (String item : this.alimentacao) {
            if (item.equalsIgnoreCase(alimento)) {
                gostaDoAlimento = true;
                break;
            }
        }

        if (gostaDoAlimento) {
            // Converte gramas para Kg e soma ao peso do animal
            this.peso += (pesoAlimentoGramas / 1000.0);
            System.out.println("O " + this.especie + " " + this.nome + " comeu " + alimento);
            this.fazerBarulho();
        } else {
            System.out.println("O " + this.especie + " " + this.nome + " não comeu " + alimento);
        }
    }
    public void exibirInformacoes() {
        System.out.println("--- Ficha do Animal ---");
        System.out.println("Nome: " + this.nome);
        System.out.println("Espécie: " + this.especie);
        System.out.println("País de Origem: " + this.paisOrigem);
        System.out.println("Peso: " + this.peso + " Kg");
        System.out.println("Classe: " + this.classeReinoAnimal);
        System.out.println("Alimentação: " + Arrays.toString(this.alimentacao));
        System.out.println("-----------------------");
    }
}
