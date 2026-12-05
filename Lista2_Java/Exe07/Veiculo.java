package Lista2_Java.Exe07;

public class Veiculo {
    protected String modelo;
    protected int velocidade;
    protected static int veiculosNaPista = 0;

    public Veiculo(String modelo){
        this.modelo = modelo;
        this.velocidade = 0;
        veiculosNaPista++;
        System.out.printf("Construtor criado para %s", modelo);
    }

    public void acelerar(){
        this.velocidade += 10;
    }

    public static int getVeiculosNaPista(){
        return veiculosNaPista;
    }
}
