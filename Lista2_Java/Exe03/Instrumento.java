package Lista2_Java.Exe03;

public class Instrumento {
    private String nome;
    private boolean afinado;
    protected int volume;

    public Instrumento(String nome){
        this.nome = nome;
        this.afinado = false;
        this.volume = 5;
    }

    //Criação da validação do volume:
    public void setVolume(int volume){
        if (volume > 10 || volume <0){
            System.out.println("Volume inválido!");
            return;
        } else{
            this.volume = volume;
        }
    }

    //Criação dos getters:
    public String getNome(){
        return nome;
    }

    public boolean isAfinado() {
        return afinado;
    }

    public int getVolume() {
        return volume;
    }

    public void afinar(){
        this.afinado = true;
        System.out.printf("%s foi afinado.", nome);
    }
}
