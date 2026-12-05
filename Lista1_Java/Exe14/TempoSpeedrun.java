package Lista1_Java.Exe14;

public class TempoSpeedrun {
    private int minutos;
    private int segundos;
    private int milissegundos;

    public TempoSpeedrun(int minutos, int segundos, int milissegundos){
        setMinutos(minutos);
        setSegundos(segundos);
        setMilissegundos(milissegundos);
    }

    //Criação dos setters com validação:
    public void setMinutos(int minutos){
        if (minutos < 0){
            throw new IllegalArgumentException("Minutos inválidos! Minutos tem que ser maior ou igual a 0.");
        }
        this.minutos = minutos;
    }

    public void setSegundos(int segundos) {
        if (segundos < 0 || segundos > 59){
            throw new IllegalArgumentException("Segundos inválidos! Segundos tem que estar entre 0 e 59.");
        }
        this.segundos = segundos;
    }

    public void setMilissegundos(int milissegundos){
        if (milissegundos < 0 || milissegundos > 999){
            throw new IllegalArgumentException("Milissegundos inválidos! Milissegundos tem que estar entre 0 e 999.");
        }
        this.milissegundos = milissegundos;
    }

    //Criação dos getters:

    public int getMinutos(){
        return minutos;
    }

    public int getSegundos() {
        return segundos;
    }

    public int getMilissegundos() {
        return milissegundos;
    }

    public String getFormatado(){
        return String.format("%02d:%02d.%03d", minutos, segundos, milissegundos);
    }

    private long emMilissegundos(){
        return (minutos * 60L * 1000L) + (segundos * 1000L) + milissegundos;
    }

    public boolean bateuRecorde(TempoSpeedrun recorde){
        return this.emMilissegundos() < recorde.emMilissegundos();
    }
}
