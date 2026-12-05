package Lista3_Java.Exe09;

public class Morcego extends Inimigo {
    public Morcego(String nome, int vida, int recompensa) {
        super(nome, vida, recompensa);
    }

    @Override
    public boolean voa() {
        return true; //Morcego voa
    }
}
