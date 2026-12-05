package Lista2_Java.Exe04;

public class Combo extends Lanche {
    private char tamanhoBebida; //p, m ou g

    public Combo(String nome, double precoBase, char tamanhoBebida){
        super(nome,precoBase);
        this.tamanhoBebida = Character.toUpperCase(tamanhoBebida);
    }

    @Override
    public double calcularPreco(){
        double precoBebida = 0.0;
        if (tamanhoBebida == 'P'){
            precoBebida = 5.0;
        } else if(tamanhoBebida == 'M'){
            precoBebida = 7.0;
        } else if (tamanhoBebida == 'G'){
            precoBebida = 9.0;
        }

        double batata = 9.0;
        double totalParcial = super.calcularPreco() + batata + precoBebida;

        //10% de desconto no pedido
        return totalParcial * 0.9;
    }
}
