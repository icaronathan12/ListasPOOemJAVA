package Lista3_Java.Exe09;

public class TorreCanhao extends Torre {
    public TorreCanhao(String nome, int custo) {
        super(nome, custo);
    }

    @Override
    public void atacar(Inimigo alvo) {
        //Causa 40 de dano, mas não acerta inimigos voadores:
        if (!alvo.voa()) {
            System.out.printf("%s disparou canhão em %s\n", nome, alvo.nome);
            alvo.receberDano(40);
        } else {
            System.out.printf("%s tentou atirar em %s, mas o alvo é voador e desviou!\n", nome, alvo.nome);
        }
    }
}