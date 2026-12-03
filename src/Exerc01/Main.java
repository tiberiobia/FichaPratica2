package Exerc01;

public class Main {
    public static void main(String[] args) {
        Carro carroA = new Carro("Toyota",
                "Corolla",
                "azul",
                2022,
                300,
                26500,
                5.5,
                TipoCombustivel.GASOLINA );
        Carro carroB = new Carro("Volkswagen",
                "Golf",
                "Preto",
                2021,
                150,
                24000,
                7.5 ,
                TipoCombustivel.DIESEL);
        Carro carroC = new Carro("Peugeot",
                "208",
                "Azul",
                2023,
                136,
                31000,
                4.8,
                TipoCombustivel.GPL );
        Carro carroD = new Carro("BMW",
                "Série 3",
                "Cinzento",
                2020,
                190,
                34500,
                13.1 ,
                TipoCombustivel.GASOLINA );
        carroA.ligar();
        carroB.ligar();
        carroC.ligar();
        carroD.ligar();

        System.out.println("o vencedor da primeira corrida é: "+carroA.corrida(carroB));
        System.out.println("o vencedor da Segunda corrida é: "+carroC.corrida(carroD));
        Carro vencedor1 = carroA.corrida(carroB);
        Carro vencedor2 = carroC.corrida(carroD);


        Carro vencedorFinal = vencedor1.corrida(vencedor2);
        System.out.println("o vencedor da corrida final é: "+vencedorFinal);



        if (vencedorFinal != null) {
            System.out.println("O vencedor final é: " + vencedorFinal.getMarca() + " " + vencedorFinal.getModelo());

            // Calcule quanto é que o vencedor da corrida final consumiria numa viagem de 65 Km
            double consumoViagem = vencedorFinal.calcularConsumo(65);
            System.out.println("Consumo numa viagem de 65 Km: " + consumoViagem + " litros.");
        } else {
            System.out.println("A corrida final terminou em empate.");
        }







    }
}
