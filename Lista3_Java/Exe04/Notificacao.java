package Lista3_Java.Exe04;

public class Notificacao {
    protected String destinatario;
    protected String mensagem;
    protected static int totalEnviadas = 0;

    public Notificacao(String destinatario, String mensagem) {
        setDestinatario(destinatario);
        setMensagem(mensagem);
    }

    public void setDestinatario(String destinatario) {
        if (destinatario == null || destinatario.trim().isEmpty()) {
            throw new IllegalArgumentException("O destinatário não pode ser vazio!");
        }
        this.destinatario = destinatario;
    }

    public void setMensagem(String mensagem) {
        if (mensagem == null || mensagem.trim().isEmpty()) {
            throw new IllegalArgumentException("A mensagem não pode ser vazia!");
        }
        this.mensagem = mensagem;
    }

    public boolean enviar() {
        System.out.printf("Enviando notificação genérica para %s: %s\n", destinatario, mensagem);
        totalEnviadas++;
        return true;
    }
}
