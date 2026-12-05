package Lista2_Java.Exe08;

public class Main {
    public static void main(String[] args) {
        //Criando treinos inválidos:
        //Nome vazio:
        try {
            Treino t1 = new Treino("", 30, 3);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado com sucesso: " + e.getMessage());
        }

        //Duracao abaixo de 5:
        try {
            TreinoCorrida t2 = new TreinoCorrida("Corrida Curta", 2, 4, 5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado com sucesso: " + e.getMessage());
        }

        //Intensidade acima de 5:
        try {
            TreinoMusculacao t3 = new TreinoMusculacao("Supino", 45, 6, 4, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado com sucesso: " + e.getMessage());
        }

        System.out.println("\n=== REGISTRANDO SEMANA DE TREINOS VALIDOS ===");
        Treino[] semanaTreinos = {
                new TreinoCorrida("Corrida Matinal", 45, 4, 8.5),
                new TreinoMusculacao("Treino de Superiores", 60, 4, 4, 12),
                new Treino("Natacao", 50, 3),
                new TreinoCorrida("Intervalado", 30, 5, 5.0),
                new TreinoMusculacao("Treino de Inferiores", 70, 5, 5, 10)
        };

        double totalCaloriasSemana = 0;

        for (Treino treino : semanaTreinos) {
            System.out.println(treino);
            totalCaloriasSemana += treino.calcularCalorias();
        }

        System.out.printf("Total de calorias gastas na semana: %.1f kcal\n", totalCaloriasSemana);
    }
}
