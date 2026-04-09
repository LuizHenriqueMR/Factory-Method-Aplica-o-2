package notificacoes;

public class WhatsAppNotificacao implements Notificacao {
    @Override
    public void enviar(String destinatario, String mensagem) {
        System.out.println("[WHATSAPP] Enviando para: " + destinatario);
        System.out.println("Mensagem: " + mensagem);
        System.out.println("Status: mensagem enviada no WhatsApp com sucesso.\n");
    }
}
