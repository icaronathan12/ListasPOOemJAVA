package Lista2_Java.Exe10;

public class Agente {
    private int id;
    private String codinome;
    private int nivelAcesso; // de 1 a 5
    private int missoesConcluidas;

    private static int contadorId = 0;

    public Agente(String codinome, int nivelAcesso) {
        contadorId++;
        this.id = contadorId;
        setCodinome(codinome);
        setNivelAcesso(nivelAcesso);
        this.missoesConcluidas = 0;
    }

    public void setCodinome(String codinome) {
        if (codinome == null || codinome.trim().isEmpty()) {
            throw new IllegalArgumentException("O codinome nao pode ser vazio!");
        }

        if (codinome.length() < 3 || codinome.length() > 12) {
            throw new IllegalArgumentException("O codinome deve ter entre 3 e 12 letras!");
        }

        //Varre caractere por caractere verificando se há espaços ou números/símbolos:
        for (int i = 0; i < codinome.length(); i++) {
            char c = codinome.charAt(i);

            if (c == ' ' || !Character.isLetter(c)) {
                throw new IllegalArgumentException("O codinome deve conter apenas letras e nenhum espaco!");
            }
        }

        this.codinome = codinome;
    }

    public void setNivelAcesso(int nivelAcesso) {
        if (nivelAcesso < 1 || nivelAcesso > 5) {
            throw new IllegalArgumentException("O nivel de acesso deve estar entre 1 e 5!");
        }
        this.nivelAcesso = nivelAcesso;
    }

    public double chanceDeSucesso(Missao m) {
        //0.4 + 0.1 * nivelAcesso, menos 0.1 por ponto de dificuldade acima do nível do agente:
        double chance = 0.4 + (0.1 * nivelAcesso);
        int diferencaDificuldade = m.getDificuldade() - nivelAcesso;
        if (diferencaDificuldade > 0) {
            chance -= (0.1 * diferencaDificuldade);
        }
        return chance;
    }

    public void concluirMissao() {
        this.missoesConcluidas++;
    }

    public int getId() {
        return id;
    }

    public String getCodinome() {
        return codinome;
    }

    public int getNivelAcesso() {
        return nivelAcesso;
    }

    public int getMissoesConcluidas() {
        return missoesConcluidas;
    }
}