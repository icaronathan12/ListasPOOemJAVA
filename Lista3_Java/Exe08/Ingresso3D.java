package Lista3_Java.Exe08;

public class Ingresso3D extends Ingresso {

    public Ingresso3D(String filme, String assento) {
        super(filme, assento);
    }

    @Override
    public double calcularPreco() {
        return super.calcularPreco() + 12.00; //Soma R$ 12.00 pelos óculos
    }
}