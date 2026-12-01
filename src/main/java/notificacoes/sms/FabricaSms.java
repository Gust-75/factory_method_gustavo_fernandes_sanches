package notificacoes.sms;

import notificacoes.FabricaNotificacoes;
import notificacoes.IntNotificacoes;

public class FabricaSms implements FabricaNotificacoes {
    @Override
    public IntNotificacoes criar() { return new NotificacaoSms(); }
}
