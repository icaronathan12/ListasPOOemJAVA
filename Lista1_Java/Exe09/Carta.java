package Lista1_Java.Exe09;

public class Carta {
    private String nome;
    private int ataque;
    private int defesa;
    private int custoMana;

    public Carta(String nome, int ataque, int defesa, int custoMana) {
        this.nome = nome;
        this.ataque = ataque;
        this.defesa = defesa;
        this.custoMana = custoMana;
    }

    public String descricao() {
        return String.format("%s [ATK %d / DEF %d] - custa %d de mana", nome, ataque, defesa, custoMana);
    }

    public boolean venceDuelo(Carta outra) {
        return this.ataque > outra.defesa;
    }
}
