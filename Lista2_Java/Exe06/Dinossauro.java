package Lista2_Java.Exe06;

public class Dinossauro{
    protected String nome;
    protected double peso;
    protected int fome;

    public Dinossauro(String nome, double peso, int fome){
        this.nome = nome;
        this.peso = peso;

        if(fome < 0 || fome > 100){
            throw new IllegalArgumentException("Fome fora da validação");
        }
        this.fome = fome;
    }

    public void comer(String alimento){

    }

    public String rugir(){
        return "...";
    }

    @Override
    public String toString(){
        return String.format("Dinossauro: %s | Peso: %.2f t | Fome: %d",
                nome, peso, fome);
    }
}
