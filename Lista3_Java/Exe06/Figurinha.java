package Lista3_Java.Exe06;

public class Figurinha {
    protected int numero;
    protected String jogador;
    protected String selecao;

    public Figurinha(int numero, String jogador, String selecao) {
        if (numero < 1 || numero > 30) {
            throw new IllegalArgumentException("O número da figurinha deve ser entre 1 e 30!");
        }
        this.numero = numero;
        this.jogador = jogador;
        this.selecao = selecao;
    }

    @Override
    public String toString() {
        //Formato ex.: "#07 Camila (Brasil)":
        return String.format("#%02d %s (%s)", numero, jogador, selecao);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Figurinha figurinha = (Figurinha) o;
        //Duas figurinhas são iguais se tiverem o mesmo número:
        return numero == figurinha.numero;
    }
}
