package Lista2_Java.Exe05;

public class Filme extends Midia{
    private int duracaoMinutos;

    public Filme(String titulo, int ano, int classificacao, int duracaoMinutos){
        super(titulo, ano, classificacao);
        this.duracaoMinutos = duracaoMinutos;
    }

    @Override
    public int duracaoTotalMinutos(){
        return this.duracaoMinutos;
    }

    @Override
    public String toString(){
        return super.toString() + "| Duração: " + duracaoMinutos + " min (Filme)";
    }
}
