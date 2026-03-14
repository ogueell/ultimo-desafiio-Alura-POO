package br.com.musicmatch.modelos;

import br.com.musicmatch.calculos.Classificavel;

public class Musica extends Audio implements Classificavel {
    private String artista;
    private String feat;
    private String produtor;

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public String getFeat() {
        return feat;
    }

    public void setFeat(String feat) {
        this.feat = feat;
    }

    public String getProdutor() {
        return produtor;
    }

    public void setProdutor(String produtor) {
        this.produtor = produtor;
    }

    @Override
    public int getClassificacao() {
        if (this.getCurtidas() >= 10000) {
            return 5;
        } else if (this.getCurtidas() >= 1000) {
            return 4;
        } else if (this.getCurtidas() >= 500) {
            return 3;
        } else if(this.getCurtidas() >= 200) {
            return 2;
        } else {
            return 1;
        }
    }

    public void exibe() {
        System.out.println("Título da música: " + getTitulo()
                + "\nArtista: " + getArtista()
                + "\nFeat: " + getFeat()
                + "\nProdutor: " + getProdutor()
                + "\nTotal de reproduções: " + getTotalReproducoes()
                + "\nTotal de curtidas: " + getCurtidas()
                + "\nClassificação (Máximo 5): " + getClassificacao());
    }
}
