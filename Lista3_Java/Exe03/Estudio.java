package Lista3_Java.Exe03;

public class Estudio {
    private Colaborador[] equipe;

    public Estudio(Colaborador[] equipe) {
        this.equipe = equipe;
    }

    public double folhaTotal() {
        double total = 0;
        for (Colaborador colaboradorAtual : equipe) {
            total += colaboradorAtual.calcularPagamento();
        }
        return total;
    }

    public Colaborador maisBemPago() {
        if (equipe == null || equipe.length == 0) return null;

        Colaborador rico = equipe[0];
        for (int i = 1; i < equipe.length; i++) {
            if (equipe[i].calcularPagamento() > rico.calcularPagamento()) {
                rico = equipe[i];
            }
        }
        return rico;
    }

    public void imprimirEquipe() {
        for (Colaborador colaboradorAtual
                : equipe) {
            System.out.println(colaboradorAtual.toString()); //Chama o toString() sobrescrito de cada um.
        }
    }
}
