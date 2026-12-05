package Lista1_Java.Exe05;

public class PetVirtual {
    private String nome;
    private int fome;
    private int energia;
    private int felicidade;

    public PetVirtual(String nome, int fome, int energia, int felicidade){
        this.nome = nome;
        this.fome = fome;
        this.energia = energia;
        this.felicidade = felicidade;
    }

    private void validarLimites(){
        if (fome < 0) fome = 0;
        if (fome > 100) fome = 100;

        if (energia < 0) energia = 0;
        if (energia > 100) energia = 100;

        if (felicidade < 0) felicidade = 0;
        if (felicidade > 100) felicidade = 100;
    }

    public void comer(){
        fome -= 30;
        energia +=10;
        validarLimites();
    }

    public void brincar(){
        felicidade += 25;
        energia -= 20;
        fome += 30;
        validarLimites();
    }

    public void dormir(){
        energia = 100;
        fome +=20;
        validarLimites();
    }

    public String humor(){
        if (fome > 70){
            return ("o bichin tá faminto");
        }
        if (energia < 20){
            return "o bichin tá exausto";
        }
        if (felicidade > 60){
            return "o bichin tá feliz";
        } else{
            return "o bichin tá entediado";
        }
    }
}
