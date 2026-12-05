package Lista3_Java.Exe10;


public class VeiculoCompartilhado {
    private static int contador = 1;
    protected String codigo;
    protected int bateria; // de 0 a 100
    protected boolean disponivel;

    public VeiculoCompartilhado(int bateria) {
        this.codigo = String.format("V%03d", contador++);
        setBateria(bateria);
        this.disponivel = true;
    }

    public void setBateria(int bateria) {
        if (bateria < 0) this.bateria = 0;
        else if (bateria > 100) this.bateria = 100;
        else this.bateria = bateria;
    }

    //Tarifa padrão de 1.00 por minuto:
    public double calcularTarifa(int minutos) {
        return minutos * 1.00;
    }

    //Sobrecarga com cupons:
    public double calcularTarifa(int minutos, String cupom) {
        double tarifaBase = calcularTarifa(minutos);
        if (cupom == null || cupom.trim().isEmpty()) {
            return tarifaBase;
        }

        String cupomUpper = cupom.toUpperCase();
        if (cupomUpper.equals("PRIMEIRA")) {
            return tarifaBase * 0.5; //50% de desconto
        } else if (cupomUpper.equals("NOITE")) {
            return tarifaBase * 0.8; //20% de desconto
        } else {
            throw new IllegalArgumentException("Cupom desconhecido ou inválido!");
        }
    }

    //Exige estar disponível e com pelo menos 20% de bateria:
    public boolean podeAlugar() {
        return disponivel && bateria >= 20;
    }

    public void consumirBateria(int minutos) {
        bateria -= minutos;
        if (bateria < 0) bateria = 0;
    }

    @Override
    public String toString() {
        return String.format("[%s] Bateria: %d%% | Disponível: %b", codigo, bateria, disponivel);
    }
}
