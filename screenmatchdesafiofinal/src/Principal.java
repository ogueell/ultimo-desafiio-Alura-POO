import br.com.musicmatch.calculos.MinhasPreferidas;
import br.com.musicmatch.modelos.Musica;
import br.com.musicmatch.modelos.Podcast;

public class Principal {
    public static void main(String[] args) {
        Musica maisUmGole = new Musica();
        maisUmGole.setTitulo("Mais Um Gole.");
        maisUmGole.setArtista("Trak");
        maisUmGole.setFeat("Bitteti");
        maisUmGole.setProdutor("Não identificado.");
        maisUmGole.setTotalReproducoes(21.727);
        maisUmGole.setCurtidas(500);
        maisUmGole.getClassificacao();
        maisUmGole.exibe();

        System.out.println("\n" +
                "\n" +
                "\n");

        Musica gasStationLove = new Musica();
        gasStationLove.setTitulo("Gas Station Love.");
        gasStationLove.setArtista("EJ Jones.");
        gasStationLove.setFeat("Não tem feat.");
        gasStationLove.setProdutor("Quality Control Music.");
        gasStationLove.setTotalReproducoes(5.717793);
        gasStationLove.setCurtidas(10000);
        gasStationLove.getClassificacao();
        gasStationLove.exibe();

        System.out.println("\n" +
                "\n" +
                "\n");

        Podcast podPah = new Podcast();
        podPah.setEntrevistador("Igão Underground, ");
        podPah.setEntrevistador2("Mítico Jovem.");
        podPah.setParticipacao("MC Loma.");
        podPah.setNumeroEpPodcast(500);
        podPah.setPatrocinadores("Colgate.");
        podPah.setTotalReproducoes(1.000005);
        podPah.setCurtidas(200000);
        podPah.getClassificacao();
        podPah.exibe();

        System.out.println("\n" +
                "\n" +
                "\n");

        Podcast flowPodcast = new Podcast();
        flowPodcast.setEntrevistador("Igor 3K.");
        flowPodcast.setParticipacao("Serjão dos foguetes.");
        flowPodcast.setNumeroEpPodcast(467);
        flowPodcast.setPatrocinadores("MC'Donalds.");
        flowPodcast.setTotalReproducoes(1.00002);
        flowPodcast.setCurtidas(300000);
        flowPodcast.getClassificacao();
        flowPodcast.exibe();

        System.out.println("\n" +
                "\n" +
                "\n");

        MinhasPreferidas preferidas = new MinhasPreferidas();
        preferidas.inclui(gasStationLove);


    }
}
