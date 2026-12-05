package Lista1_Java.Exe11;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList <Zumbi> horda = new ArrayList<>();

        horda.add(new Zumbi("Comum"));
        horda.add(new Zumbi("Tanque"));
        horda.add(new Zumbi("Corredor"));
        horda.add(new Zumbi("Alienígena"));
        horda.add(new Zumbi("Corredor"));
        horda.add(new Zumbi("Comum"));

        System.out.println("======= HORDA =======");
        Zumbi maisRapido = horda.get(0);

        for(Zumbi zumbiAtual : horda){
            System.out.println(zumbiAtual.descricao());

            if (zumbiAtual.getVelocidade() > maisRapido.getVelocidade()){
                maisRapido = zumbiAtual;
            }
        }
        System.out.println();
        System.out.printf("Tamanho da horda: %d\n", Zumbi.tamanhoDaHorda());
        System.out.printf("Zumbi mais rápido: Zumbi #%d (%s) | Velocidade: %d\n",
                maisRapido.getId(), maisRapido.getTipo(), maisRapido.getVelocidade());

    }
}
