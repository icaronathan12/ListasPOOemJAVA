package Lista1_Java.Exe04;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public Jogador mvp;
    public int abatesSquad;
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in).useLocale(Locale.US);
        ArrayList <Jogador> jogadores = new ArrayList<>();

        for (int i = 0; i < 5; i++){
            System.out.printf("===== Jogador %d =====", i+1);
            System.out.println();
            System.out.println("Nick: ");
            String nickname = leitor.nextLine();

            System.out.println("Abates: ");
            int abates = leitor.nextInt();

            System.out.println("Dano causado: ");
            double danoCausado = leitor.nextDouble();
            leitor.nextLine();

            //Cria o objeto:
            Jogador jogador = new Jogador();
            jogador.setNickname(nickname);
            jogador.setAbates(abates);
            jogador.setDanoCausado(danoCausado);

            //Adiciona o objeto à lista:
            jogadores.add(jogador);
        }

        int abatesSquad = 0;
        Jogador mvp = jogadores.get(0);

        for (Jogador jogadorAtual : jogadores){
            if (jogadorAtual.getDanoCausado() > mvp.getDanoCausado()){
                mvp = jogadorAtual;
            }
            abatesSquad += jogadorAtual.getAbates();
            System.out.printf("Nickname: %s | Abates: %d | Dano causado: %.2f\n",
                    jogadorAtual.getNickname(), jogadorAtual.getAbates(), jogadorAtual.getDanoCausado());
        }
        System.out.printf("Abates do Squad: %d\n", abatesSquad);
        System.out.printf("MVP: %s", mvp.getNickname());

    }

}