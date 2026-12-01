package notificacoes.email;

import notificacoes.FabricaNotificacoes;
import notificacoes.IntNotificacoes;

public class FabricaEmail implements FabricaNotificacoes {
    @Override
    public IntNotificacoes criar() { return new NotificacaoEmail(); }
}
