package Lista3_Java.Exe08;

public class IngressoIMAX extends Ingresso3D {

    public IngressoIMAX(String filme, String assento) {
        super(filme, assento);
    }

    @Override
    public double calcularPreco() {
        return super.calcularPreco() + 10.00; //Usa super.calcularPreco() (que já puxa o 3D) e soma mais 10.00
    }
}
