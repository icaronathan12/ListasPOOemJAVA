package Lista3_Java.Exe10;

public class CarroEletrico extends VeiculoCompartilhado {

    public CarroEletrico(int bateria) {
        super(bateria);
    }

    @Override
    public double calcularTarifa(int minutos) {
        //1.20 por minuto mais 8.00 de seguro:
        return 8.00 + (minutos * 1.20);
    }

    @Override
    public boolean podeAlugar() {
        //Exige pelo menos 40% de bateria:
        return disponivel && bateria >= 40;
    }

    @Override
    public void consumirBateria(int minutos) {
        //Gasta 2% de bateria por minuto:
        bateria -= (minutos * 2);
        if (bateria < 0) bateria = 0;
    }

    // Método próprio
    public void carregar() {
        this.bateria = 100;
        System.out.printf("Carro %s foi totalmente recarregado para 100%% de bateria!\n", codigo);
    }

    @Override
    public String toString() {
        return "Carro Elétrico " + super.toString();
    }
}