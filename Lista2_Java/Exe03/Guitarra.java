package Lista2_Java.Exe03;

public class Guitarra extends Instrumento{
    private int numeroCordas;

    public Guitarra(String nome, int numeroCordas){
        super(nome);
        if (numeroCordas == 6 || numeroCordas == 7){
            this.numeroCordas = numeroCordas;
        } else{
            this.numeroCordas = 6;
        }
    }

    public void solo(){
        if(isAfinado() && getVolume() > 5){
            System.out.printf("Solinho de %s ativado com %d cordas e volume no %d\n",
                    getNome(), numeroCordas, getVolume());
        } else {
            System.out.printf("%s desafinado ou com volume igual ou abaixo de 5\n", getNome());
        }
    }
}
