package Exerc02;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria("12345", "Aline");
        ContaBancaria conta2 = new ContaBancaria("99887", "Maria Clara");
        ContaBancaria conta3 = new ContaBancaria("98765","Beatriz Tiberio");

        conta1.depositar(1000);
        conta2.depositar(2000);
        conta2.depositar(10000);



        conta1.transferencia(conta2, 500);
        conta1.transferencia(conta2, 4000);

        conta1.pedirEmprestimo(1000);
        conta2.pedirEmprestimo(1000);

        conta1.imprimirEspecificacoes();
        conta2.imprimirEspecificacoes();
        conta3.imprimirEspecificacoes();
    }
}
