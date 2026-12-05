package Lista2_Java.Exe10;

public class Piloto extends Agente {
    private String veiculo;

    public Piloto(String codinome, int nivelAcesso, String veiculo) {
        super(codinome, nivelAcesso);
        this.veiculo = veiculo;
    }

    @Override
    public double chanceDeSucesso(Missao m) {
        double chance = super.chanceDeSucesso(m);
        if (m.getTipo().equals("fuga")) {
            chance += 0.25; //Bônus em fuga
        }
        return Math.min(chance, 0.95);
    }

    public String getVeiculo() {
        return veiculo;
    }
}
