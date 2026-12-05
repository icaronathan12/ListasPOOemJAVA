package Lista1_Java.Exe11;

public class Zumbi {
    private int id;
    private String tipo;
    private int vida;
    private int velocidade;
    private static int zumbisCriados = 0;

    //Construtor só com o tipo:
    public Zumbi(String tipo){
        zumbisCriados++;
        this.id = zumbisCriados;

        String tipoLower = tipo.toLowerCase();

        if (tipoLower.equals("comum")){
            this.tipo = "comum";
            this.vida = 50;
            this.velocidade = 2;
        } else if(tipoLower.equals("corredor")){
            this.tipo = "corredor";
            this.vida = 30;
            this.velocidade = 6;
        } else if (tipoLower.equals("tanque")){
            this.tipo = "tanque";
            this.vida = 200;
            this.velocidade = 1;
        } else{
            this.tipo = "comum";
            this.vida = 50;
            this.velocidade = 2;
        }
    }

    public static int tamanhoDaHorda(){
        return zumbisCriados;
    }

    //Criação dos getters:
    public int getId(){
        return id;
    }

    public String getTipo(){
        return tipo;
    }

    public int getVida(){
        return vida;
    }

    public int getVelocidade() {
        return velocidade;
    }

    public String descricao(){
        return String.format("Zumbi: %d | Tipo: %s | Vida: %d | Velocidade: %d",
                id, tipo, vida, velocidade);
    }
}
