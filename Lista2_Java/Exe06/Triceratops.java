package Lista2_Java.Exe06;

public class Triceratops extends Dinossauro{

    public Triceratops(String nome, double peso, int fome){
        super(nome, peso, fome);
    }

    @Override
    public void comer(String alimento){
        if (alimento.equalsIgnoreCase("plantas")){
            this.fome -= 30;
            System.out.printf("Triceratops comeu planta! Fome reduzida em 30 pontos!");
            if (this.fome < 0){
                this.fome = 0;
            }
        } else{
            System.out.printf("Triceratops recusou %s! Só come plantas.", alimento);
        }
    }

    @Override
    public String rugir(){
        return "Muuuuuuu (Triceratops barulhando tudo!)";
    }
}
