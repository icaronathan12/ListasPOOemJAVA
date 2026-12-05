package Lista1_Java.Exe14;

public class Main {
    public static void main(String[] args) {
        //Criando o objeto com o recorde:
        TempoSpeedrun recorde = new TempoSpeedrun(7,4,92);
        TempoSpeedrun tempo1 = new TempoSpeedrun(7,9,670);
        TempoSpeedrun tempo2 = new TempoSpeedrun(8,12,60);
        TempoSpeedrun tempo3 = new TempoSpeedrun(6,44,915);
        TempoSpeedrun [] tempos = {tempo1, tempo2, tempo3};

        for (int i = 0; i < tempos.length; i++ ){
            TempoSpeedrun tempoAtual = tempos[i];
            System.out.println("Tentativa " + (i + 1) + ": " + tempoAtual.getFormatado());
            System.out.println("Bateu recorde? " + tempoAtual.bateuRecorde(recorde));
            System.out.println();
        }

        try{
            TempoSpeedrun tempoErrado = new TempoSpeedrun(5, 72, 000);
        } catch (IllegalArgumentException e){
            System.out.printf("Exceção capturada: %s", e.getMessage());
        }
    }
}