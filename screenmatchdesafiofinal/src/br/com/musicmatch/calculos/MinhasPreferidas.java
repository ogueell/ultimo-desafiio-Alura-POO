package br.com.musicmatch.calculos;

import br.com.musicmatch.modelos.Audio;

public class MinhasPreferidas {

    public void inclui(Audio audio) {
        if(audio.getClassificacao() >= 4) {
            System.out.println(audio.getTitulo() + " é considerado sucesso absoluto" +
                    " e preferido por todos!");
        } else {
            System.out.println(audio.getTitulo() + " também está sendo muito ouvido," +
                    " adicione à sua lista para ouvir depois.");
        }
    }
}