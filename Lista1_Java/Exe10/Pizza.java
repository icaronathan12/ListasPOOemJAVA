package Lista1_Java.Exe10;

public class Pizza {
    private String sabor;
    private char tamanho;
    private boolean bordaRecheada;

    //Construtor com tudo:
    public Pizza(String sabor, char tamanho, boolean bordaRecheada){
        this.sabor = sabor;
        this.tamanho = tamanho;
        this.bordaRecheada = bordaRecheada;
    }

    //Construtor só com sabor:
    public Pizza(String sabor){
        this(sabor, 'M', false);
    }

    //Construtor sem parâmetros:
    public Pizza(){
        this("Mussarela", 'M', false);
    }

    public double calcularPreco(){
        double precoBase = 0;

        switch (tamanho){
            case 'P':
                precoBase = 30;
                break;

            case 'M':
                precoBase = 40;
                break;

            case 'G':
                precoBase = 55;
                break;
        }

        if (bordaRecheada){
            precoBase += 8.0;
        }

        return precoBase;
    }

    //Getters:
    public String getSabor(){
        return sabor;
    }

    public char getTamanho() {
        return tamanho;
    }

    public boolean isBordaRecheada() {
        return bordaRecheada;
    }
}
