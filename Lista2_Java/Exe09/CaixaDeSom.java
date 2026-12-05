package Lista2_Java.Exe09;

public class CaixaDeSom extends Dispositivo {
    private int volume;
    private String musicaAtual;

    public CaixaDeSom(String nome, int volume, String musicaAtual) {
        super(nome);
        this.volume = volume;
        this.musicaAtual = musicaAtual;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

    public void setMusicaAtual(String musicaAtual) {
        this.musicaAtual = musicaAtual;
    }

    @Override
    public String status() {
        return String.format("Caixa de Som [%s] | Estado: %s | Volume: %d | Musica: %s",
                nome, ligado ? "Ligada" : "Desligada", volume, musicaAtual);
    }
}