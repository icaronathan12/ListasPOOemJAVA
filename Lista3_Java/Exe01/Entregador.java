package Lista3_Java.Exe01;

public class Entregador {
    protected String nome;
    protected int pedidosEntregues;

    public Entregador(String nome, int pedidosEntregues){
        this.nome = nome;
        this.pedidosEntregues = pedidosEntregues;
    }

    public String meio(){
        return "a pé";
    }

    public double tempoEstimado(double distanciaKm){
        return distanciaKm * 12.0; //12 min por km
    }
}
