package ui.android;

import ui.Botao;
import ui.FabricaComponentes;
import ui.Input;

public class FabricaAndroid implements FabricaComponentes {
    @Override
    public Botao criarBotao() { return new BotaoAndroid(); }

    @Override
    public Input criarInput() { return new InputAndroid(); }
}
