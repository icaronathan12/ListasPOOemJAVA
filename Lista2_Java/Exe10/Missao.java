package Lista2_Java.Exe10;

public class Missao {
    private String nome;
    private String tipo; // "invasao", "infiltracao" ou "fuga"
    private int dificuldade; // de 1 a 5

    public Missao(String nome, String tipo, int dificuldade) {
        setNome(nome);
        setTipo(tipo);
        setDificuldade(dificuldade);
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome da missao nao pode ser vazio!");
        }
        this.nome = nome;
    }

    public void setTipo(String tipo) {
        if (tipo == null || (!tipo.equalsIgnoreCase("invasao") &&
                !tipo.equalsIgnoreCase("infiltracao") &&
                !tipo.equalsIgnoreCase("fuga"))) {
            throw new IllegalArgumentException("Tipo de missao invalido! Use: invasao, infiltracao ou fuga.");
        }
        this.tipo = tipo.toLowerCase();
    }

    public void setDificuldade(int dificuldade) {
        if (dificuldade < 1 || dificuldade > 5) {
            throw new IllegalArgumentException("A dificuldade deve estar entre 1 e 5!");
        }
        this.dificuldade = dificuldade;
    }

    public String getNome() {
        return nome;
    }

    public String getTipo() {
        return tipo;
    }

    public int getDificuldade() {
        return dificuldade;
    }
}
