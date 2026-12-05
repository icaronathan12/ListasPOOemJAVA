package Lista2_Java.Exe03;

public class Bateria extends Instrumento{
    private int quantidadePratos;

    public Bateria(String nome, int quantidadePratos){
        super(nome);
        this.quantidadePratos = quantidadePratos;
    }

    public void viradaDeBateria(){
        volume +=2;
        if (volume > 10){
            volume = 10;
        }
        System.out.printf("%s deu uma virada foda! Indo para %d pratos e volume igual a %d\n", getNome(), quantidadePratos, getVolume());
    }
}
