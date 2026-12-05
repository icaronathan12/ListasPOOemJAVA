package Lista3_Java.Exe04;

public class NotificacaoSMS extends Notificacao {

    public NotificacaoSMS(String destinatario, String mensagem) {
        super(destinatario, mensagem);
    }

    @Override
    public boolean enviar() {
        if (mensagem.length() > 160) {
            System.out.println("SMS muito longo");
            return false;
        }

        System.out.printf("[SMS] Para: %s | Mensagem: %s\n", destinatario, mensagem);
        totalEnviadas++;
        return true;
    }
}
