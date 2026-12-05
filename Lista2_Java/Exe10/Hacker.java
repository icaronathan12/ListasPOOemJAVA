package Lista2_Java.Exe10;


public class Hacker extends Agente {
    private String linguagemFavorita;

    public Hacker(String codinome, int nivelAcesso, String linguagemFavorita) {
        super(codinome, nivelAcesso);
        this.linguagemFavorita = linguagemFavorita;
    }

    @Override
    public double chanceDeSucesso(Missao m) {
        double chance = super.chanceDeSucesso(m);
        if (m.getTipo().equals("invasao")) {
            chance += 0.25; //Bônus em invasão
        }
        //Limita o resultado a no máximo 0.95:
        return Math.min(chance, 0.95);
    }

    public String getLinguagemFavorita() {
        return linguagemFavorita;
    }
}