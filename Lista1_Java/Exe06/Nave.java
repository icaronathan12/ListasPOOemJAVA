package Lista1_Java.Exe06;

public class Nave {
    private String nome;
    private double combustivel;
    private double x;
    private double y;

    public Nave(String nome, double combustivel, double x, double y){
        this.nome = nome;
        this.combustivel = combustivel;
        this.x = x;
        this.y = y;
    }

    public boolean mover(double dx, double dy){
        double distanciaMovimento = Math.sqrt((dx * dx) + (dy * dy));

        if (combustivel < distanciaMovimento){
            System.out.println("Movimento não realizado: Combustível insuficiente!");
            return false;
        }

        combustivel -= distanciaMovimento;
        x += dx;
        y += dy;
        return true;
    }

    public double distanciaBase(){
        return Math.sqrt(x * x + y * y);
    }

    public void abastecer(double litros){
        combustivel += litros;
    }

    public String relatorio(){
        return String.format("Posição: (%.1f, %.1f) | " +
                        "Combustível: %.1f | " +
                        "Distância da base: %.2f",
                x, y, combustivel, distanciaBase());
    }

}
