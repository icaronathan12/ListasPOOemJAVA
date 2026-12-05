package Lista2_Java.Exe09;


public class Casa {
    private Dispositivo[] dispositivos;

    public Casa(Dispositivo[] dispositivos) {
        this.dispositivos = dispositivos;
    }

    public void modoCinema() {
        System.out.println("\n--- ATIVANDO MODO CINEMA ---");
        for (Dispositivo d : dispositivos) {
            if (d instanceof Lampada) {
                Lampada l = (Lampada) d; //Casting explícito
                l.ligar();
                l.setBrilho(20);
                l.setCor("azul");
            } else if (d instanceof ArCondicionado) {
                ArCondicionado ar = (ArCondicionado) d; //Casting explícito
                ar.ligar();
                ar.setTemperatura(22);
            } else if (d instanceof CaixaDeSom) {
                CaixaDeSom cs = (CaixaDeSom) d; //Casting explícito
                cs.desligar();
            }
        }
    }

    public void modoFesta() {
        System.out.println("\n--- ATIVANDO MODO FESTA ---");
        for (Dispositivo d : dispositivos) {
            if (d instanceof Lampada) {
                Lampada l = (Lampada) d;
                l.ligar();
                l.setBrilho(100);
                l.setCor("roxo");
            } else if (d instanceof ArCondicionado) {
                ArCondicionado ar = (ArCondicionado) d;
                ar.ligar();
                ar.setTemperatura(18);
            } else if (d instanceof CaixaDeSom) {
                CaixaDeSom cs = (CaixaDeSom) d;
                cs.ligar();
                cs.setVolume(9);
                cs.setMusicaAtual("The Weeknd - Less Than Zero");
            }
        }
    }

    public void desligarTudo() {
        System.out.println("\n--- DESLIGANDO TUDO NA CASA ---");
        for (Dispositivo d : dispositivos) {
            d.desligar();
        }
    }

    public void imprimirStatusCasa() {
        System.out.println("\n=== STATUS ATUAL DOS DISPOSITIVOS DA CASA ===");
        for (Dispositivo d : dispositivos) {
            System.out.println(d.status());
        }
    }
}