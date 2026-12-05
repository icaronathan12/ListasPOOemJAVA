package Lista2_Java.Exe08;

public class TreinoCorrida extends Treino{
    private double distanciaKm;

    public TreinoCorrida(String nome, int duracaoMinutos, int intensidade, double distanciaKm){
        super(nome, duracaoMinutos, intensidade);
        setDistanciaKm(distanciaKm);
    }

    public void setDistanciaKm(double distanciaKm) {
        if (distanciaKm <= 0){
            throw new IllegalArgumentException("A distância em KM tem que ser maior que 0!");
        }
        this.distanciaKm = distanciaKm;
    }

    public double getDistanciaKm(){
        return distanciaKm;
    }

    @Override
    public double calcularCalorias(){
        return (distanciaKm * 60) + super.calcularCalorias();
    }

    public double pace(){
        return (double) getDuracaoMinutos() / distanciaKm;
    }

    @Override
    public String toString() {
        return String.format("Treino de Corrida: %s | Duracao: %d min | Distancia: %.2f km | Pace: %.2f min/km | Calorias: %.1f kcal",
                getNome(), getDuracaoMinutos(), distanciaKm, pace(), calcularCalorias());
    }

}
