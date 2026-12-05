package Lista2_Java.Exe04;

public class Lanche {
    protected String nome;
    protected double precoBase;

    public Lanche(String nome, double precoBase){
        this.nome = nome;
        this.precoBase = precoBase;
    }

    public double calcularPreco(){
        return this.precoBase;
    }

    public String descricao(){
        return String.format("Nome: %s | R$ %.2f", nome, calcularPreco());
    }
}
