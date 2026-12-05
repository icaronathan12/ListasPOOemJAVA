package Lista2_Java.Exe01;

public class RoboGarcom extends Robo{
    private int pedidosEntregues;

    public RoboGarcom(String nome){
        super(nome);
        this.pedidosEntregues = 0;
    }

    public void servir(String prato){
        if (this.bateria < 10){
            System.out.printf("%s: Bateria fraca, voltando para recarregar!\n", nome);
            return;
        }
        this.bateria -= 10;
        this.pedidosEntregues++;
        System.out.printf("%s serviu o prato %s.", nome, prato);
    }
}
