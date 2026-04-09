package app;

import notificacoes.EmailNotificacaoFactory;
import notificacoes.NotificacaoFactory;
import notificacoes.PushNotificacaoFactory;
import notificacoes.SmsNotificacaoFactory;
import notificacoes.WhatsAppNotificacaoFactory;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== APLICAÇÃO 2 - FACTORY METHOD + OCP ===\n");
        System.out.println("Nesta versão foi adicionado o canal WhatsApp sem alterar as classes já existentes.\n");

        NotificacaoFactory emailFactory = new EmailNotificacaoFactory();
        NotificacaoFactory smsFactory = new SmsNotificacaoFactory();
        NotificacaoFactory pushFactory = new PushNotificacaoFactory();
        NotificacaoFactory whatsappFactory = new WhatsAppNotificacaoFactory();

        emailFactory.processarEnvio("cliente@email.com", "Seu boleto foi gerado.");
        smsFactory.processarEnvio("(64) 99999-0000", "Seu pagamento foi confirmado.");
        pushFactory.processarEnvio("clienteApp01", "Há uma nova atualização disponível.");
        whatsappFactory.processarEnvio("(64) 98888-1111", "Seu pedido saiu para entrega.");
    }
}
