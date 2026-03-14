package br.com.musicmatch.modelos;

import br.com.musicmatch.calculos.Classificavel;

public class Audio implements Classificavel {
    private String titulo;
    private double duracao;
    private double totalReproducoes;
    private int curtidas;
    private String favoritos;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public double getDuracao() {
        return duracao;
    }

    public void setDuracao(double duracao) {
        this.duracao = duracao;
    }

    public double getTotalReproducoes() {
        return totalReproducoes;
    }

    public void setTotalReproducoes(double totalReproducoes) {
        this.totalReproducoes = totalReproducoes;
    }

    public int getCurtidas() {
        return curtidas;
    }

    public void setCurtidas(int curtidas) {
        this.curtidas += curtidas;
    }

    public void reproduzir() {
        System.out.println("Reproduzindo: " + getTitulo());
    }

    public int curtir(int curtir) {
        return this.curtidas += curtir;
    }

    @Override
    public int getClassificacao() {
        return 0;
    }
}
