package Lista2_Java.Exe07;

public class CarroDeCorrida extends Carro{
    private int numero;
    private boolean turbo;

    public CarroDeCorrida(String modelo, String cor, int numero, boolean turbo){
        super(modelo, cor); //Chama o construtor de Carro.
        this.numero = numero;
        this.turbo = turbo;
        System.out.printf("Construtor de CarroDeCorrida executado para o carro número %d",numero);
    }

    @Override
    public void acelerar(){
        super.acelerar(); //Chamou o acelerar de Carro também.

        //Dobra a velocidade se tiver turbo:
        if (turbo){
            this.velocidade *=2;
        }

        //Limite de velocidade em 350:
        if (this.velocidade > 350){
            this.velocidade = 350;
        }
    }
}
