package notificacoes;

/** Cliente: depende apenas das abstrações (DIP). */
public class ServicoNotificacao {
    private final FabricaNotificacoes fabrica;

    public ServicoNotificacao(FabricaNotificacoes fabrica) {
        this.fabrica = fabrica;
    }

    public void notificar(String destino, String mensagem) {
        IntNotificacoes notificacao = fabrica.criar();
        notificacao.enviar(destino, mensagem);
    }
}
