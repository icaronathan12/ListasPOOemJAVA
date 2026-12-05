package Lista3_Java.Exe07;

public class Criatura {
    protected String nome;
    protected int vida;
    protected int ataque;

    public Criatura(String nome, int vida, int ataque) {
        this.nome = nome;
        this.vida = vida;
        this.ataque = ataque;
    }

    public String grito() {
        return "Grr!";
    }

    public int multiplicador(Criatura alvo) {
        return 100; //Dano normal em porcentagem
    }

    public void atacar(Criatura alvo) {
        System.out.println(this.nome + " grita: " + this.grito());

        int mult = this.multiplicador(alvo);
        int dano = (this.ataque * mult) / 100;

        alvo.vida -= dano;
        if (alvo.vida < 0) {
            alvo.vida = 0;
        }

        System.out.printf("%s atacou %s! Multiplicador: %d%% | Dano causado: %d | Vida restante de %s: %d\n",
                this.nome, alvo.nome, mult, dano, alvo.nome, alvo.vida);
    }
}
