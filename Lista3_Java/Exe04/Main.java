package Lista3_Java.Exe04;

public class Main {
    public static void main(String[] args) {
        //TESTANDO CRIAÇÃO DE E-MAIL INVÁLIDO:
        try {
            NotificacaoEmail emailInvalido = new NotificacaoEmail("joaosilvaimp", "Ola", "Teste");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro capturado com sucesso: " + e.getMessage());
        }

        System.out.println("\n=== MONTANDO A FILA DE NOTIFICAÇÕES ===");

        String msgPushLonga = "Esta é uma mensagem muito longa enviada por push para testar o corte automático de caracteres do sistema.";
        String smsLongo = "Este SMS é extremamente longo propositalmente para ultrapassar o limite estabelecido de cento e sessenta caracteres permitidos pelo sistema de envio de mensagens curtas via operadora móvel.";

        Notificacao[] fila = {
                new NotificacaoEmail("contato@empresa.com", "Bem-vindo ao nosso sistema!", "Boas-vindas"),
                new NotificacaoPush("usuario123", msgPushLonga, "AppFitness"),
                new NotificacaoSMS("83999998888", "Oi, tudo bem? Passando para lembrar da reuniao de hoje as 14h."),
                new NotificacaoSMS("83888887777", smsLongo),
                new NotificacaoEmail("suporte@loja.com", "Seu pedido foi despachado.", "Atualizacao de Pedido"),
                new NotificacaoPush("gamer99", "Nova conquista desbloqueada!", "GameApp")
        };

        CentralDeNotificacoes central = new CentralDeNotificacoes();
        central.dispararTodas(fila);
    }
}
