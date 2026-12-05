package Lista3_Java.Exe07;


public class CriaturaFogo extends Criatura {

    public CriaturaFogo(String nome, int vida, int ataque) {
        super(nome, vida, ataque);
    }

    @Override
    public String grito() {
        return "Chamas purificadoras!";
    }

    @Override
    public int multiplicador(Criatura alvo) {
        if (alvo instanceof CriaturaPlanta) {
            return 200; //Dano 200 contra planta
        } else if (alvo instanceof CriaturaAgua) {
            return 50;  //Dano 50 contra água
        }
        return 100;
    }
}
