package Lista2_Java.Exe09;

public class Lampada extends Dispositivo{
    private int brilho;
    private String cor;

    public Lampada(String nome, int brilho, String cor) {
        super(nome);
        this.brilho = brilho;
        this.cor = cor;
    }

    public void setBrilho(int brilho){
        this.brilho = brilho;
    }

    public void setCor(String cor){
        this.cor = cor;
    }

    @Override
    public String status() {
        // Exemplo de uso direto do atributo 'nome' herdado como protected
        return String.format("Lampada [%s] -> Estado: %s | Brilho: %d%% | Cor: %s",
                nome, ligado ? "Ligada" : "Desligada", brilho, cor);
    }

}
