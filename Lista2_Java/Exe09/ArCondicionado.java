package Lista2_Java.Exe09;

public class ArCondicionado extends Dispositivo {
    private int temperatura;

    public ArCondicionado(String nome, int temperatura) {
        super(nome);
        this.temperatura = temperatura;
    }

    public void setTemperatura(int temperatura) {
        this.temperatura = temperatura;
    }

    @Override
    public String status() {
        return String.format("Ar-Condicionado [%s] | Estado: %s | Temperatura: %d C",
                nome, ligado ? "Ligado" : "Desligado", temperatura);
    }
}