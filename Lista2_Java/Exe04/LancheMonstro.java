package Lista2_Java.Exe04;

public class LancheMonstro extends Lanche{
    private int quantidadeCarnes;

    public LancheMonstro(String nome, double precoBase, int quantidadeCarnes){
        super(nome, precoBase);

        //Validação da quantidade de carnes:
        if (quantidadeCarnes < 2 || quantidadeCarnes > 5){
            throw new IllegalArgumentException("A quantidade de carnes tem que estar entre 2 e 5");
        }
        this.quantidadeCarnes = quantidadeCarnes;
    }

    int carnesExtras = this.quantidadeCarnes - 1;

    @Override
    public double calcularPreco(){
        return super.calcularPreco() + carnesExtras * 12;
    }
}
