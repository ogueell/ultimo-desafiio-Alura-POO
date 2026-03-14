package br.com.musicmatch.modelos;

import br.com.musicmatch.calculos.Classificavel;

public class Podcast extends Audio implements Classificavel {
    private String entrevistador;
    private String entrevistador2 = "";
    private String participacao;
    private String patrocinadores;
    private int numeroEpPodcast;

    public String getEntrevistador() {
        return entrevistador;
    }

    public void setEntrevistador(String entrevistador) {
        this.entrevistador = entrevistador;
    }

    public String getEntrevistador2() {
        return entrevistador2;
    }

    public void setEntrevistador2(String entrevistador2) {
        this.entrevistador2 = entrevistador2;
    }

    public String getParticipacao() {
        return participacao;
    }

    public void setParticipacao(String participacao) {
        this.participacao = participacao;
    }

    public String getPatrocinadores() {
        return patrocinadores;
    }

    public void setPatrocinadores(String patrocinadores) {
        this.patrocinadores = patrocinadores;
    }

    public int getNumeroEpPodcast() {
        return numeroEpPodcast;
    }

    public void setNumeroEpPodcast(int numeroEpPodcast) {
        this.numeroEpPodcast = numeroEpPodcast;
    }

    @Override
    public int getClassificacao() {
        if (this.getCurtidas() >= 10000) {
            return 5;
        } else if (this.getCurtidas() >= 1000) {
            return 4;
        } else if (this.getCurtidas() >= 500) {
            return 3;
        } else if (this.getCurtidas() >= 200) {
            return 2;
        } else {
            return 1;
        }
    }

    public void exibe() {
        System.out.println("\nEntrevistador(es): " + getEntrevistador() + "" + getEntrevistador2()
                + "\nEntrevistado: " + getParticipacao()
                + "\nNúmero do episódio do PodCast: " + getNumeroEpPodcast()
                + "\nPatrocinador(es): " + getPatrocinadores()
                + "\nTotal de reproduções: " + getTotalReproducoes()
                + "\nTotal de curtidas: " + getCurtidas()
                + "\nClassificação (Máximo 5): " + getClassificacao());
    }
}
