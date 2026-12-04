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
        if (valor <= 0) {
            System.out.println("Erro: O valor a depositar deve ser superior a zero.");
            return;
        }
        this.saldo += valor;
        System.out.printf("%.2f€ depositados na conta %s.%n", valor, this.iban);
    }

    public void levantar(double valor) {
        if (valor <= 0) {
            System.out.println("Erro: O valor a levantar deve ser superior a zero.");
            return;
        }
        if (valor > this.saldo) {
            System.out.printf("Erro: Saldo insuficiente na conta %s. Levantamento de %.2f€ recusado.%n", this.iban, valor);
            return;
        }
        this.saldo -= valor;
        System.out.printf("%.2f€ levantados da conta %s.%n", valor, this.iban);
    }


    public void transferencia(ContaBancaria contaDestino, double valor) {
        if (contaDestino == null) {
            System.out.println("Erro: A conta de destino não existe.");
            return;
        }
        if (this == contaDestino || this.iban.equals(contaDestino.getIban())) {
            System.out.println("Erro: Não é possível transferir para a própria conta.");
            return;
        }
        if (valor <= 0) {
            System.out.println("Erro: O valor da transferência deve ser superior a zero.");
            return;
        }
        if (valor > this.saldo) {
            System.out.printf("Erro: Saldo insuficiente na conta %s. Transferência de %.2f€ recusada.%n", this.iban, valor);
            return;
        }

        this.saldo -= valor;
        contaDestino.saldo += valor;
        System.out.printf("%.2f€ transferidos da conta %s para a conta %s.%n", valor, this.iban, contaDestino.iban);
    }
    public void pedirEmprestimo(double valorPedido) {
        if (valorPedido <= 0) {
            System.out.println("Erro: O valor do empréstimo deve ser superior a zero.");
            return;
        }
        if (this.valorDivida > 0) {
            System.out.println("Erro: Pedido recusado porque já tem uma dívida ativa.");
            return;
        }

        double limiteEmprestimo = this.saldo * this.margemEmprestimo;

        if (valorPedido > limiteEmprestimo) {
            System.out.printf("Erro: Pedido recusado porque o valor pedido é muito alto (limite máximo: %.2f€).%n", limiteEmprestimo);
            return;
        }

        this.saldo += valorPedido;
        this.valorDivida += valorPedido;
        System.out.printf("Sucesso: Empréstimo de %.2f€ concedido.%n", valorPedido);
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
