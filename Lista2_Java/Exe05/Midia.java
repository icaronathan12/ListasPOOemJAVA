package Lista2_Java.Exe05;

public class Midia {
    protected String titulo;
    protected int ano;
    protected int classificacao;

    public Midia(String titulo, int ano, int classificacao) {
        this.titulo = titulo;
        this.ano = ano;

        //Validação das classificações:
        if (classificacao == 0 || classificacao == 10 || classificacao == 12 ||
                classificacao == 14 || classificacao == 16 || classificacao == 18) {
            this.classificacao = classificacao;
        } else {
            throw new IllegalArgumentException("Classificação indicativa inválida! Use: 0, 10, 12, 14, 16 ou 18.");
        }
    }

    public int duracaoTotalMinutos() {
        return 0;
    }

    public String toString() {
        return String.format("Título %s | Ano: %d | Classificação: %d anos",
                titulo, ano, classificacao);
    }
}