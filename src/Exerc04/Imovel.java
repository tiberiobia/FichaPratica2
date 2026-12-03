package Exerc04;

public class Imovel {
    private String rua;
    private int numeroPorta;
    private String cidade;
    private TipoImovel tipo;
    private TipoAcabamento acabamento;
    private double areaTotal;
    private int numeroQuartos;
    private int numeroCasasBanho;
    private double areaPiscina;

    public Imovel(String rua, int numeroPorta, String cidade, TipoImovel tipo, TipoAcabamento acabamento, double areaTotal, int numeroQuartos, int numeroCasasBanho, double areaPiscina) {
        this.rua = rua;
        this.numeroPorta = numeroPorta;
        this.cidade = cidade;
        this.tipo = tipo;
        this.acabamento = acabamento;
        this.areaTotal = areaTotal;
        this.numeroQuartos = numeroQuartos;
        this.numeroCasasBanho = numeroCasasBanho;
        this.areaPiscina = areaPiscina;
    }

    public void setAcabamento(TipoAcabamento acabamento) {
        this.acabamento = acabamento;
    }

    public double calcularValor(){
        double total=0;
        switch (this.tipo){
            case APARTAMENTO :
                total+=areaTotal*1000;
                break;
            case CASA:
                total+=areaTotal*3000;
                break;
            case MANSAO:
                total+=areaTotal*5000;
                break;

        }
        total += this.numeroQuartos * 7500;
        total += this.numeroCasasBanho * 10500;
        total += this.areaPiscina * 1000;

        // acabamento
        switch (this.acabamento) {
            case PARA_RESTAURO:
                total *= 0.50; // Desconto de 50%
                break;
            case USADA:
                total *= 0.90; // Desconto de 10%
                break;
            case NOVA:
                // Sem alterações
                break;
            case NOVA_COM_ALTO_ACABAMENTO:
                total *= 1.25; // Valorização de 25%
                break;
        }

        return total;


    }
    public Imovel compararImoveis(Imovel imovelComparar){
        if (imovelComparar == null) {
            return this;
        }

        if (this.calcularValor() >= imovelComparar.calcularValor()) {
            return this;
        } else {
            return imovelComparar;
        }
    }
    public void exibirEspecificacoes() {
        System.out.println("=== Especificações do Imóvel ===");
        System.out.println("Morada: " + rua + ", nº " + numeroPorta + " - " + cidade);
        System.out.println("Tipo: " + tipo);
        System.out.println("Acabamento: " + acabamento);
        System.out.println("Área Total: " + areaTotal + " m²");
        System.out.println("Quartos: " + numeroQuartos);
        System.out.println("Casas de Banho: " + numeroCasasBanho);
        System.out.println("Área da Piscina: " + areaPiscina + " m²");
        System.out.printf("Valor Avaliado: %.2f €\n", calcularValor());
        System.out.println("================================");
    }
}
