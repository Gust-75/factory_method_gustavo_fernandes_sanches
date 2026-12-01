package notificacoes.email;

import notificacoes.IntNotificacoes;

public class NotificacaoEmail implements IntNotificacoes {
    @Override
    public void enviar(String destino, String mensagem) {
        System.out.println("E-mail para " + destino + ": " + mensagem);
    }
}
