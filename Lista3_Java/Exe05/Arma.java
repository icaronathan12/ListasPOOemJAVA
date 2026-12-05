package Lista3_Java.Exe05;

public class Arma extends Item {
    protected int dano;
    protected int durabilidade;

    public Arma(String nome, double peso, int dano) {
        super(nome, peso);
        this.dano = dano;
        this.durabilidade = 100; //Começa em 100
    }

    @Override
    public void usar() {
        if (durabilidade >= 10) {
            durabilidade -= 10;
            System.out.printf("Atacando com a arma %s! Dano: %d. Durabilidade restante: %d\n", nome, dano, durabilidade);
        } else {
            System.out.printf("A arma %s está quebrada e não pode ser usada!\n", nome);
        }
    }

    public void afiar() {
        durabilidade = 100;
        System.out.printf("A arma %s foi afiada e recuperou a durabilidade (100).\n", nome);
    }
}
