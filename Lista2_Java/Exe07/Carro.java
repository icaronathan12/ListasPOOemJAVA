package Lista2_Java.Exe07;

public class Carro extends Veiculo{
    protected String cor;

    public Carro(String modelo, String cor){
        super(modelo);
        this.cor = cor;
        System.out.printf("Construtor de Carro criado para %s", modelo);
    }

    @Override
    public void acelerar(){
        this.velocidade +=20; //Carro aumenta 20 de velocidade
    }
}
