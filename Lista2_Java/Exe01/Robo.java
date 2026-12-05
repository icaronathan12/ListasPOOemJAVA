package Lista2_Java.Exe01;

public class Robo {
    protected String nome; //o protected é o meio termo entre public e private, as subclasses podem mexer nela
    protected int bateria;

    public Robo(String nome){
        this.nome = nome;
        this.bateria = 100;
    }

    public void carregar(){
        this.bateria = 100;
    }

    public String status(){
        return String.format("Nome: %s | Bateria: %d%%", nome, bateria);
    }
}
