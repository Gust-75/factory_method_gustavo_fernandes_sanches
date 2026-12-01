package ui.ios;

import ui.Botao;
import ui.FabricaComponentes;
import ui.Input;

public class FabricaIos implements FabricaComponentes {
    @Override
    public Botao criarBotao() { return new BotaoIos(); }

    @Override
    public Input criarInput() { return new InputIos(); }
}
