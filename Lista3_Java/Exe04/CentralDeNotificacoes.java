package Lista3_Java.Exe04;

public class CentralDeNotificacoes {

    public void dispararTodas(Notificacao[] fila) {
        int sucessos = 0;
        int falhas = 0;

        for (Notificacao notificacaoAtual : fila) {
            if (notificacaoAtual != null) {
                boolean enviou = notificacaoAtual.enviar();
                if (enviou) {
                    sucessos++;
                } else {
                    falhas++;
                }
            }
        }

        System.out.println("\n--- RELATÓRIO FINAL DA CENTRAL ---");
        System.out.printf("Notificações enviadas com sucesso: %d\n", sucessos);
        System.out.printf("Notificações que falharam: %d\n", falhas);
        //Acessando o contador static diretamente pela classe:
        System.out.printf("Total geral contabilizado em totalEnviadas: %d\n", Notificacao.totalEnviadas);
    }
}
