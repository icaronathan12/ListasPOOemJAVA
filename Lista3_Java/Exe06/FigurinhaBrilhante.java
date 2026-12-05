package Lista3_Java.Exe06;


public class FigurinhaBrilhante extends Figurinha {

    public FigurinhaBrilhante(int numero, String jogador, String selecao) {
        super(numero, jogador, selecao);
    }

    @Override
    public String toString() {
        return super.toString() + " BRILHANTE";
    }
}