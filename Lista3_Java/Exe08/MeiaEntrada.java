package Lista3_Java.Exe08;


public class MeiaEntrada extends Ingresso {
    protected String tipoDocumento; //"estudante", "professor" ou "idoso"

    public MeiaEntrada(String filme, String assento, String tipoDocumento) {
        super(filme, assento);
        setTipoDocumento(tipoDocumento);
    }

    public void setTipoDocumento(String tipoDocumento) {
        if (tipoDocumento == null ||
                (!tipoDocumento.equalsIgnoreCase("estudante") &&
                        !tipoDocumento.equalsIgnoreCase("professor") &&
                        !tipoDocumento.equalsIgnoreCase("idoso"))) {
            throw new IllegalArgumentException("Tipo de documento inválido! Deve ser estudante, professor ou idoso.");
        }
        this.tipoDocumento = tipoDocumento;
    }

    @Override
    public double calcularPreco() {
        return super.calcularPreco() / 2.0; //Custa metade
    }
}