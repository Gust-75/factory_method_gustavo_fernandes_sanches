package ui;

/** Fluxo comum: conhece apenas abstrações (DIP). */
public abstract class AplicacaoUI {
    private final FabricaComponentes fabrica;

    protected AplicacaoUI(FabricaComponentes fabrica) {
        this.fabrica = fabrica;
    }

    public final void renderizar() {
        Botao botao = fabrica.criarBotao();
        Input input = fabrica.criarInput();
        botao.renderizar();
        input.renderizar();
    }
}
