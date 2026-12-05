package Lista2_Java.Exe01;

public class RoboAspirador extends Robo{
    private int sujeiraColetada;

    public RoboAspirador(String nome){
        super(nome);
        this.sujeiraColetada = 0;
    }

    public void limpar(String comodo){
        if (this.bateria < 10){
            System.out.printf("%s: Bateria fraca, voltando para recarregar!\n", nome);
            return;
        }
        this.bateria -= 15;
        if (this.bateria < 0){
            this.bateria = 0;
        }
        this.sujeiraColetada += 50;
        System.out.printf("%s limpou o cômodo %s.", nome, comodo);
    }
}
