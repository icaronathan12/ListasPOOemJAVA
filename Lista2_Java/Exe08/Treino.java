package Lista2_Java.Exe08;

public class Treino {
    private String nome;
    private int duracaoMinutos;
    private int intensidade;

    public Treino(String nome, int duracaoMinutos, int intensidade){
        setNome(nome);
        setDuracaoMinutos(duracaoMinutos);
        setIntensidade(intensidade);

    }

    public void setNome(String nome){
        if (nome == null || nome.trim().isEmpty()){
            throw new IllegalArgumentException("Nome do treino não pode ser vazio!");
        }
        this.nome = nome;
    }

    public void setDuracaoMinutos(int duracaoMinutos){
        if (duracaoMinutos < 5 || duracaoMinutos > 240){
            throw new IllegalArgumentException("O treino deve conter entre 5 e 240 minutos!");
        }
        this.duracaoMinutos = duracaoMinutos;
    }

    public void setIntensidade(int intensidade){
        if (intensidade < 1 || intensidade > 5){
            throw new IllegalArgumentException("A intensidade tem que estar entre 1 e 5!");
        }
        this.intensidade = intensidade;
    }

    public String getNome(){
        return nome;
    }

    public int getDuracaoMinutos() {
        return duracaoMinutos;
    }

    public int getIntensidade() {
        return intensidade;
    }

    public double calcularCalorias(){
        return getDuracaoMinutos() * getIntensidade() * 2;
    }

    @Override
    public String toString() {
        return String.format("Treino: %s | Duracao: %d min | Intensidade: %d | Calorias: %.1f kcal",
                getNome(), getDuracaoMinutos(), getIntensidade(), calcularCalorias());
    }
}
