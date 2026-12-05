package Lista2_Java.Exe09;

public class Main {
    public static void main(String[] args) {
        Dispositivo[] meusDispositivos = {
                new Lampada("Lampada Sala", 50, "branco"),
                new Lampada("Lampada Quarto", 80, "amarelo"),
                new ArCondicionado("Ar Sala", 24),
                new CaixaDeSom("Soundbar", 5, "Musica ambiente"),
                new Lampada("Lampada Cozinha", 100, "branco")
        };

        Casa minhaCasa = new Casa(meusDispositivos);

        //Estado inicial:
        minhaCasa.imprimirStatusCasa();

        //Modo Cinema e imprime o status:
        minhaCasa.modoCinema();
        minhaCasa.imprimirStatusCasa();

        //Modo Festa e imprime o status:
        minhaCasa.modoFesta();
        minhaCasa.imprimirStatusCasa();

        //Desliga tudo e imprime o status final:
        minhaCasa.desligarTudo();
        minhaCasa.imprimirStatusCasa();
    }
}
