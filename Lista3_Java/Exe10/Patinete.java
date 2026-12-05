package Lista3_Java.Exe10;

public class Patinete extends VeiculoCompartilhado {

    public Patinete(int bateria) {
        super(bateria);
    }

    @Override
    public double calcularTarifa(int minutos) {
        //1.00 de desbloqueio mais 0.50 por minuto:
        return 1.00 + (minutos * 0.50);
    }

    @Override
    public void consumirBateria(int minutos) {
        //Gasta 1% de bateria por minuto:
        bateria -= minutos;
        if (bateria < 0) bateria = 0;
    }

    @Override
    public String toString() {
        return "Patinete " + super.toString();
    }
}