package Exerc01;

import java.time.Year;

public class Carro {
    private String marca;
    private String modelo;
    private String cor;
    private int ano;
    private int potencia;
    private int cilindrada;
    private double consumoLitros100Km;
    private TipoCombustivel tipoCombustivel;

    public Carro(String marca, String modelo, String cor, int ano, int potencia, int cilindrada, double consumoLitros100Km, TipoCombustivel tipoCombustivel) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.ano = ano;
        this.potencia = potencia;
        this.cilindrada = cilindrada;
        this.consumoLitros100Km = consumoLitros100Km;
        this.tipoCombustivel = tipoCombustivel;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getCor() {
        return cor;
    }

    public int getAno() {
        return ano;
    }

    public int getPotencia() {
        return potencia;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public double getConsumoLitros100Km() {
        return consumoLitros100Km;
    }

    public TipoCombustivel getTipoCombustivel() {
        return tipoCombustivel;
    }

    public int getIdade() {
        int anoAtual = Year.now().getValue(); // Ou coloca o ano fixo, ex: 2026
        return anoAtual - this.ano;
    }

    public void ligar(){
        int idade = getIdade();
        if(idade>30){
            if(this.tipoCombustivel == TipoCombustivel.DIESEL){
                System.out.println("Deita um pouco de fumo... Custa a pegar... O carro está ligado!");
                System.out.println("Vrum-vrum-vrum");
            }else {
                System.out.println("Custa a pegar... O carro está ligado!");
                System.out.println("Vrum-vrum-vrum");
            }

        }if (this.potencia<250){
            System.out.println("O carro está ligado!");
            System.out.println("Vruummmmmmm");
        } else {
            System.out.println("O carro está ligado!");
            System.out.println("VRUUMMMMMMM");
        }

    }

    public Carro corrida(Carro adversario) {//retorna um objeto da classe
        if (adversario == null) {
            return this;
        }

        if (this.potencia > adversario.potencia) {
            return this;
        } else if (adversario.potencia > this.potencia) {
            return adversario;
        }
        // Primeiro desempate: Cilindrada
        if (this.cilindrada > adversario.cilindrada) {
            return this;
        } else if (adversario.cilindrada > this.cilindrada) {
            return adversario;
        }

        // Segundo desempate:  maior ano
        if (this.ano > adversario.ano) {
            return this;
        } else if (adversario.ano > this.ano) {
            return adversario;
        }

        // Empate técnico em todos os critérios
        return null;

    }
    public double calcularConsumo(double kmRodado){
        if (kmRodado < 0) {
            return 0.0; // Evita valores negativos
        }
        return (this.consumoLitros100Km * kmRodado) / 100.0;

    }


}