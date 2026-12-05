package Lista2_Java.Exe04;

public class LancheVegano extends Lanche{
    public LancheVegano (String nome, double precoBase){
        super(nome, precoBase);
    }

    @Override
    public String descricao(){
        return String.format("%s (100% vegetal)", super.descricao());
    }
}