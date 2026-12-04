package Exerc06;

public class Main {
    public static void main(String[] args) {
        Atleta a1 = new Atleta("Pedro Pichardo",
                "Triplo Salto",
                1.86,
                80.0,
                "Portugal",
                1);
        Atleta a2 = new Atleta("Armand Duplantis",
                "Salto com Vara",
                1.81,
                79.0,
                "Suécia",
                1);
        Atleta a3 = new Atleta("Patrícia Mamona",
                "Triplo Salto",
                1.66,
                56.0,
                "Portugal",
                4);
        Atleta a4 = new Atleta("Simone Biles",
                "Ginástica Artística",
                1.42, 47.0,
                "EUA",
                1);
        Atleta a5 = new Atleta("Fernando Pimenta",
                "Canoagem",
                1.82,
                78.0,
                "Portugal",
                2);
        Atleta a6 = new Atleta("Noah Lyles",
                "Atletismo 100m",
                1.80,
                70.0,
                "EUA",
                1);


        Competicao compPortugal = new Competicao("Meeting de Lisboa",
                "Portugal",
                5);
        Competicao compEUA = new Competicao("Grand Prix Nova Iorque",
                "EUA",
                4);

        System.out.println("--- INSCRIÇÕES ---");
        System.out.println("Incriçoes Meeting de Lisboa");
        compPortugal.inscreverAtleta(a1);
        compPortugal.inscreverAtleta(a2);
        compPortugal.inscreverAtleta(a3);
        compPortugal.inscreverAtleta(a4);

        System.out.println("Incriçoes Grand Prix Nova Iorque");
        compEUA.inscreverAtleta(a3);
        compEUA.inscreverAtleta(a5);
        compEUA.inscreverAtleta(a6);

        System.out.println("Participantes Meeting de Lisboa");
        compPortugal.listarParticipantes();
        System.out.println("Incriçoes Meeting de Lisboa");
        compEUA.listarParticipantes();

        compPortugal.atletasDaCasa();
        compEUA.atletasDaCasa();

    }
}
