package Exerc02;

public class ContaBancaria {
    private String iban;
    private String titular;
    private double saldo=0;
    private int anoAbertura=2025;
    private double margemEmprestimo=0.5;
    private double valorDivida=0;



    public ContaBancaria(String iban, String titular ){
        this.iban=iban;
        this.titular=titular;
    }

    // Métodos Getters
    public String getIban() {
        return iban;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }


    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println(valor + "€ depositados na conta " + this.iban);
        } else {
            System.out.println("O valor a depositar deve ser superior a zero.");
        }
    }

    public void levantar(double valor) {
        if (valor <= this.saldo) {
            this.saldo -= valor;
            System.out.println(valor + "€ levantados da conta " + this.iban);
        } else {
            System.out.println("Saldo insuficiente na conta " + this.iban + ". Levantamento de " + valor + "€ foi recusado");
        }
    }

    // Método para transferir
    public void transferencia(ContaBancaria contaDestino, double valor) {
        if (valor <= this.saldo) {
            this.saldo -= valor;
            contaDestino.saldo += valor;
            System.out.println(valor + "€ transferidos da conta " + this.iban + " para a conta " + contaDestino.iban);
        } else {
            System.out.println("Saldo insuficiente na conta " + this.iban + ". Transferência de " + valor + "€ para a conta " + contaDestino.iban + " foi recusado");
        }

    }
    public void pedirEmprestimo(double valorPedido) {
        // Verificar se já existe dívida
        if (this.valorDivida > 0) {
            System.out.println("Erro: Pedido recusado porque já tem uma dívida ativa.");
            return;
        }

        // limite máximo permitido
        double limiteEmprestimo = this.saldo * this.margemEmprestimo;

        // Verificar se o valor pedido ultrapassa o limite
        if (valorPedido > limiteEmprestimo) {
            System.out.println("Erro: Pedido recusado porque o valor pedido é muito alto (limite máximo: " + limiteEmprestimo + " €).");
        } else {
            // Conceder o empréstimo: atualiza saldo e dívida
            this.saldo += valorPedido;
            this.valorDivida += valorPedido;
            System.out.println("Sucesso: Empréstimo de " + valorPedido + " € concedido.");
        }
    }
    public void amortizarEmprestimo(double valor){

        if (valor <= 0) {
            System.out.println("Erro: O valor a amortizar deve ser superior a 0€.");
            return;
        }
        if (valor > this.valorDivida) {
            System.out.println("Erro: Valor em excesso. A dívida atual é de apenas " + this.valorDivida + "€.");
            return;
        }
        if (valor > this.saldo) {
            System.out.println("Erro: Saldo insuficiente para realizar a amortização.");
            return;
        }

        this.saldo -= valor;
        this.valorDivida -= valor;
        System.out.println("Amortização de " + valor + "€ efetuada com sucesso! Dívida restante: " + this.valorDivida + "€.");

    }
    public void imprimirEspecificacoes() {
        System.out.println("---Especificações da conta ---");
        System.out.println("Nome do titular: " + this.titular);
        System.out.println("IBAN: " + this.iban);
        System.out.println("Saldo: " +this.saldo);
        System.out.println();
    }
}
