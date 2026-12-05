package Lista3_Java.Exe04;

public class NotificacaoPush extends Notificacao {
    private String nomeDoApp;

    public NotificacaoPush(String destinatario, String mensagem, String nomeDoApp) {
        super(destinatario, mensagem);
        this.nomeDoApp = nomeDoApp;
    }

    @Override
    public boolean enviar() {
        String msgFinal = mensagem;
        //Mensagens com mais de 50 caracteres cortadas e adiciona "...":
        if (msgFinal.length() > 50) {
            msgFinal = msgFinal.substring(0, 47) + "...";
        }
        System.out.printf("[Push - %s] Para: %s | Mensagem: %s\n", nomeDoApp, destinatario, msgFinal);
        totalEnviadas++;
        return true;
    }

    public String getNomeDoApp() {
        return nomeDoApp;
    }
}