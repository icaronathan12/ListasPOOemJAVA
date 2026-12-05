package Lista3_Java.Exe07;

public class CriaturaAgua extends Criatura {

    public CriaturaAgua(String nome, int vida, int ataque) {
        super(nome, vida, ataque);
    }

    @Override
    public String grito() {
        return "Onda devastadora!";
    }

    @Override
    public int multiplicador(Criatura alvo) {
        if (alvo instanceof CriaturaFogo) {
            return 200; //Dano 200 contra fogo
        } else if (alvo instanceof CriaturaPlanta) {
            return 50;  //Dano 50 contra planta
        }
        return 100;
    }
}
