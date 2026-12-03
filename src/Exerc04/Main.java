package Exerc04;

public class Main {
    public static void main(String[] args) {
        Imovel imovel1 = new Imovel(
                "Rua das Flores",
                120,
                "Porto",
                TipoImovel.MANSAO,
                TipoAcabamento.NOVA_COM_ALTO_ACABAMENTO,
                200.0,
                4,
                3,
                5.0
        );

        Imovel imovel2 = new Imovel(
                "Avenida da Liberdade",
                45,
                "Lisboa",
                TipoImovel.CASA,
                TipoAcabamento.USADA,
                110.0,
                3,
                2,
                0.0
        );

        Imovel imovelmaisCaro=imovel1.compararImoveis(imovel2);

        imovelmaisCaro.exibirEspecificacoes();


    }
}
