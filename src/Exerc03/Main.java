package Exerc03;

public class Main {
    public static void main(String[] args) {
        String[] dietaLeao = {"Carne", "Frango", "Javali"};
        Animal simba = new Animal(
                "Simba",
                "Leão",
                "Quénia",
                190.5,
                dietaLeao,
                ClasseReinoAnimal.MAMIFERO
        );
        simba.fazerBarulho();
        simba.comer("Semente ",500.0);
        double peso=simba.getPeso();
        System.out.println("peso do Simba é: "+peso);
        simba.comer("Frango",500.0);
        peso=simba.getPeso();
        System.out.println("peso do Simba é: "+peso);

        simba.exibirInformacoes();

    }
}
