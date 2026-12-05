package Lista3_Java.Exe09;

public class TorreGelo extends Torre {
    public TorreGelo(String nome, int custo) {
        super(nome, custo);
    }

    @Override
    public void atacar(Inimigo alvo) {
        //Causa 5 de dano em qualquer inimigo e, se for gelo/voa (dobro em quem voa), causa o dobro:
        int dano = 5;
        if (alvo.voa()) {
            dano *= 2;
            System.out.printf("%s lançou estaca de gelo congelante em %s voador! Dano dobrado: %d\n", nome, alvo.nome, dano);
        } else {
            System.out.printf("%s lançou estaca de gelo em %s. Dano: %d\n", nome, alvo.nome, dano);
        }
        alvo.receberDano(dano);
    }
}
