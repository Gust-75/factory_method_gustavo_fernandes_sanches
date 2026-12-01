package notificacoes.sms;

import notificacoes.IntNotificacoes;

public class NotificacaoSms implements IntNotificacoes {
    @Override
    public void enviar(String destino, String mensagem) {
        System.out.println("SMS para " + destino + ": " + mensagem);
    }
}
