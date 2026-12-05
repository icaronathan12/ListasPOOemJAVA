package Lista3_Java.Exe09;

public class Ogro extends Inimigo {
    public Ogro(String nome, int vida, int recompensa) {
        super(nome, vida, recompensa);
    }

    @Override
    public void receberDano(int dano) {
        //Sofre só metade do dano por conta da armadura:
        int danoReduzido = dano / 2;
        super.receberDano(danoReduzido);
    }
}
