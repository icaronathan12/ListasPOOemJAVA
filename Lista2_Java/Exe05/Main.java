package Lista2_Java.Exe05;

public class Main {
    public static void main(String[] args) {
        Filme filme1 = new Filme("Interstelar", 2014, 10, 169);
        Filme filme2 = new Filme("Dumbo", 2022, 0, 100);
        Serie serie1 = new Serie("La Casa de Papel", 2021, 18, 5, 8, 55);
        Serie serie2 = new Serie("Stranger Things", 2016, 16, 4, 8, 50);

        Midia[] maratona = {filme1, filme2, serie1, serie2};

        int totalMinutos = 0;

        System.out.println("====== MARATONA ======");
        for (Midia mAtual : maratona){
            System.out.println(mAtual);
            totalMinutos += mAtual.duracaoTotalMinutos();
        }

        int horas = totalMinutos / 60;
        int minutos = totalMinutos % 60;

        //Levando em conta que o fim de semana tem 2 dias e o limite são 16 horas = 32 horas ou 1920 min
        int limiteFimDeSemanaMin = 1920;

        if (totalMinutos <= limiteFimDeSemanaMin){
            System.out.println("A maratona CABE no fim de semana! (16 horas por dia)");
        } else{
            System.out.println("A maratona NÃO CABE no fim de semana (16 horas por dia)");
        }
    }
}