package Lista3_Java.Exe09;

public class Torre {
    protected String nome;
    protected int custo;

    public Torre(String nome, int custo) {
        this.nome = nome;
        this.custo = custo;
    }

    //Comportamento genérico se precisar:
    public void atacar(Inimigo alvo) {
    }
}
