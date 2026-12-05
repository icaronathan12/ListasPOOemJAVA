package Lista2_Java.Exe06;

public class TRex extends Dinossauro{

    public TRex(String nome, double peso, int fome){
        super(nome, peso, fome);
    }

    @Override
    public void comer(String alimento){
        if (alimento.equalsIgnoreCase("carne")){
            this.fome -=50;
            System.out.printf("TRex comeu carne! Fome reduzida em 50 pontos!");
            if (this.fome < 0){
                this.fome = 0;
            }
        } else{
            System.out.printf("TRex recusou %s! Só come carne.", alimento);
        }
    }

    @Override
    public String rugir(){
        return "ROOOOOOOOOOWW (TRex barulhando tudo!)";
    }
}
