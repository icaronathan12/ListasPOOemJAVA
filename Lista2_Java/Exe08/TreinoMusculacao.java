package Lista2_Java.Exe08;

public class TreinoMusculacao extends Treino{
    private int series;
    private int repeticoes;

    public TreinoMusculacao(String nome, int duracaoMinutos, int intensidade, int series, int repeticoes){
        super(nome, duracaoMinutos, intensidade);
        setSeries(series);
        setRepeticoes(repeticoes);
    }

    public void setSeries(int series) {
        if (series < 1 || series > 10){
            throw new IllegalArgumentException("O treino deve conter entre 1 e 10 séries!");
        }
        this.series = series;
    }

    public void setRepeticoes(int repeticoes) {
        if (repeticoes < 1 || repeticoes > 30){
            throw new IllegalArgumentException("As séries têm que conter entre 1 e 30 repetições!");
        }
        this.repeticoes = repeticoes;
    }

    public int getSeries() {
        return series;
    }

    public int getRepeticoes() {
        return repeticoes;
    }

    @Override
    public double calcularCalorias(){
        return (series * repeticoes)* 0.5 + super.calcularCalorias();
    }

    @Override
    public String toString() {
        return String.format("Treino de Musculacao: %s | Duracao: %d min | Series: %d | Repeticoes por serie: %d | Calorias: %.1f kcal",
                getNome(), getDuracaoMinutos(), series, repeticoes, calcularCalorias());
    }
}
