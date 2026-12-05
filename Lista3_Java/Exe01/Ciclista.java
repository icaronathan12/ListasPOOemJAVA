package Lista3_Java.Exe01;

public class Ciclista extends Entregador{
    public Ciclista(String nome, int pedidosEntregues){
        super(nome, pedidosEntregues);
    }

    @Override
    public String meio(){
        return "bike";
    }

    @Override
    public double tempoEstimado(double distanciaKm){
        return distanciaKm * 4.0; //4 min por km
    }
}
