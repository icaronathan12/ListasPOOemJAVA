package Lista3_Java.Exe09;

public class Inimigo {
    protected String nome;
    protected int vida;
    protected int recompensa; //moedas

    public Inimigo(String nome, int vida, int recompensa) {
        this.nome = nome;
        this.vida = vida;
        this.recompensa = recompensa;
    }

    public void receberDano(int dano) {
        vida -= dano;
        if (vida < 0) {
            vida = 0;
        }
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public boolean voa() {
        return false; //Inimigos terrestres não voam (padrão)
    }
}
