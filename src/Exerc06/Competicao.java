package Exerc06;

import Exerc05.Pessoa;

public class Competicao {
    private String nomeComp;
    private String paisConp;
    private Atleta[] listaAtleta;
    private int totalAtletas = 0;

    public Competicao(String nomeComp, String paisConp, int maxInscrito) {
        this.nomeComp = nomeComp;
        this.paisConp = paisConp;
        this.listaAtleta = new Atleta[maxInscrito];
    }


    public void  inscreverAtleta(Atleta atleta){
        if (this.totalAtletas < this.listaAtleta.length) {
            this.listaAtleta[this.totalAtletas] = atleta;
            this.totalAtletas++;
            System.out.println("Atleta inscrito com sucessso!!");
        } else {
            System.out.println("Erro: maximo de aletas inscritos atingido. Não é possível adicionar mais atletas.");
        }

    }
    public void  listarParticipantes (){
        System.out.println("-- Total participantes --");
        for (int i = 0; i < totalAtletas; i++) {
            this.listaAtleta[i].exibirDetalhes();
        }
    }

    public void atletasDaCasa (){
        boolean encontrou = false;
        System.out.println("-- Atletas da casa --");
        for (int i = 0; i < totalAtletas; i++) {
            if (listaAtleta[i].getPais().equalsIgnoreCase(this.paisConp)){
                listaAtleta[i].exibirDetalhes();
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Não existem atletas do país anfitrião inscritos nesta competição.");
        }
    }
}
