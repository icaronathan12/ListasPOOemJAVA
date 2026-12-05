package Lista2_Java.Exe10;

public class MestreDoDisfarce extends Agente {
    private int disfarcesDisponiveis;

    public MestreDoDisfarce(String codinome, int nivelAcesso, int disfarcesDisponiveis) {
        super(codinome, nivelAcesso);
        this.disfarcesDisponiveis = disfarcesDisponiveis;
    }

    @Override
    public double chanceDeSucesso(Missao m) {
        double chance = super.chanceDeSucesso(m);
        if (m.getTipo().equals("infiltracao")) {
            if (disfarcesDisponiveis > 0) {
                chance += 0.25; //Bônus se tiver disfarces
                disfarcesDisponiveis--; //Diminui a cada missão desse tipo
            }
        }
        return Math.min(chance, 0.95);
    }

    public int getDisfarcesDisponiveis() {
        return disfarcesDisponiveis;
    }
}