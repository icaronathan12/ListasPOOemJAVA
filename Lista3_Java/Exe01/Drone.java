package Lista3_Java.Exe01;

public class Drone extends Entregador{
    public Drone (String nome, int pedidosEntregues){
        super(nome, pedidosEntregues);
    }

    @Override
    public String meio(){
        return "drone";
    }

    @Override
    public double tempoEstimado(double distanciaKm){
        if (distanciaKm > 8.0){
            return -1.0;
        }
        return distanciaKm * 1.0; //1 min por km
    }
}
