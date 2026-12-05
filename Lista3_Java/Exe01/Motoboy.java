package Lista3_Java.Exe01;

public class Motoboy extends Entregador{
    public Motoboy(String nome, int pedidosEntregues){
        super(nome, pedidosEntregues);
    }

    @Override
    public String meio(){
        return "moto";
    }

    @Override
    public double tempoEstimado(double distanciaKm){
        return (distanciaKm * 2.0) + 5.0; //2 min por km + 5 min pra estacionar
    }
}

