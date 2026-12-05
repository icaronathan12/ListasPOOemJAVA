package Lista2_Java.Exe01;

public class Main {
    public static void main(String[] args) {
        RoboAspirador aspirador = new RoboAspirador("AspiraTudo");
        RoboGarcom garcom = new RoboGarcom("EntregaTudo");

        for(int i = 0; i < 10; i++){
            aspirador.limpar("Quarto\n");
        }


        System.out.println(aspirador.status());
        System.out.println();

        for (int i = 0; i <12; i++){
            garcom.servir("Spagheti\n");
        }

        System.out.println(garcom.status());
        System.out.println();

        System.out.println("RECARGA\n");
        aspirador.carregar();
        garcom.carregar();

        System.out.println(aspirador.status());
        System.out.println(garcom.status());
    }
}

/* Resposta da pergunta:
O RoboAspirador consegue chamar carregar() pelo fato de que ele herda da classe mãe Robo (extends),
por essa razão, os atributos, métodos definidos na classe mãe são herdados e passados
para as classes filhas, como é o caso da classe RoboAspirador.
*/
