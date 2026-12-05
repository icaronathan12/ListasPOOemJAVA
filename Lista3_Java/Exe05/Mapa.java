package Lista3_Java.Exe05;

public class Mapa extends Item {
    protected String destino;

    public Mapa(String nome, double peso, String destino) {
        super(nome, peso);
        this.destino = destino;
    }

    @Override
    public void usar() {
        System.out.printf("Lendo mapa %s. Destino principal: %s\n", nome, destino);
    }

    public void marcarTesouro(int x, int y) {
        System.out.printf("Tesouro marcado no mapa %s nas coordenadas X: %d, Y: %d!\n", nome, x, y);
    }
}