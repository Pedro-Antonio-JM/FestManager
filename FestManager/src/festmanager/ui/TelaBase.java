package festmanager.ui;

import festmanager.persistencia.DadosSistema;
import javafx.scene.control.Tab;

public abstract class TelaBase extends Tab {

    protected DadosSistema dados;

    public TelaBase(String titulo, DadosSistema dados) {
        super(titulo);
        this.dados = dados;
        this.setClosable(false);
    }

    public abstract void atualizar();
}
