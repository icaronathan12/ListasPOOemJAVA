package Lista2_Java.Exe09;

public class Dispositivo {
    protected String nome;
    protected boolean ligado;

    public Dispositivo(String nome){
        this.nome = nome;
        this.ligado = false;
    }

    public void ligar(){
        this.ligado = true;
    }

    public void desligar(){
        this.ligado = false;
    }

    public String status() {
        return String.format("Dispositivo: %s | Estado: %s", nome, ligado ? "Ligado" : "Desligado");
    }

}
