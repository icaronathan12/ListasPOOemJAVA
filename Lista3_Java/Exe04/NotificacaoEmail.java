package Lista3_Java.Exe04;

public class NotificacaoEmail extends Notificacao {
    private String assunto;

    public NotificacaoEmail(String destinatario, String mensagem, String assunto) {
        super(destinatario, mensagem);
        //O construtor lança um erro caso não tenha o @:
        if (!destinatario.contains("@")) {
            throw new IllegalArgumentException("E-mail inválido! O destinatário deve conter '@'.");
        }
        this.assunto = assunto;
    }

    @Override
    public boolean enviar() {
        System.out.printf("[E-mail] Para: %s | Assunto: %s | Mensagem: %s\n", destinatario, assunto, mensagem);
        totalEnviadas++;
        return true;
    }

    public String getAssunto() {
        return assunto;
    }
}