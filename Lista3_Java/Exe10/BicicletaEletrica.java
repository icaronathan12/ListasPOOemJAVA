package Lista3_Java.Exe10;

public class BicicletaEletrica extends VeiculoCompartilhado {

    public BicicletaEletrica(int bateria) {
        super(bateria);
    }

    @Override
    public double calcularTarifa(int minutos) {
        //0.40 por minuto:
        return minutos * 0.40;
    }

    @Override
    public void consumirBateria(int minutos) {
        //Gasta 1% de bateria a cada 2 minutos:
        bateria -= (minutos / 2);
        if (bateria < 0) bateria = 0;
    }

    @Override
    public String toString() {
        return "Bicicleta Elétrica " + super.toString();
    }
}