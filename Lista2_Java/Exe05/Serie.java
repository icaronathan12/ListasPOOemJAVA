package Lista2_Java.Exe05;

public class Serie extends Midia{
    private int temporadas;
    private int episodiosPorTemporada;
    private int minutosPorEpisodio;

    public Serie(String titulo, int ano, int classificacao, int temporadas, int episodiosPorTemporada, int minutosPorEpisodio) {
        super(titulo, ano, classificacao);
        this.temporadas = temporadas;
        this.episodiosPorTemporada = episodiosPorTemporada;
        this.minutosPorEpisodio = minutosPorEpisodio;
    }

    @Override
    public int duracaoTotalMinutos(){
        return temporadas * episodiosPorTemporada * minutosPorEpisodio;
    }

    @Override
    public String toString(){
        return super.toString() + "| Duração total da série: " + duracaoTotalMinutos() + " min (Série)";
    }
}
