package Lista2_Java.Exe06;

public class Velociraptor extends Dinossauro{
    private int tamanhoBando;

    public Velociraptor(String nome, double peso, int fome, int tamanhoBando){
        super(nome, peso, fome);
        this.tamanhoBando = tamanhoBando;
    }

    @Override
    public void comer(String alimento){
        if (alimento.equalsIgnoreCase("carne")){
            this.fome -= 10 * this.tamanhoBando;
            System.out.printf("Velociraptor comeu carne! Fome reduzida em %d pontos!", 10*tamanhoBando );
            if (this.fome < 0){
                this.fome = 0;
            }
        } else{
            System.out.printf("Velociraptor recusou %s! Só come carne.", alimento);
        }
    }

    @Override
    public String rugir(){
        return "Grooooooh (Velociraptor barulhando tudo!)";
    }
}
