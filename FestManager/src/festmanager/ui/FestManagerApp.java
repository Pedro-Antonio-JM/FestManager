package festmanager.ui;

import festmanager.excecoes.PersistenciaException;
import festmanager.persistencia.DadosSistema;
import festmanager.persistencia.RepositorioArquivo;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class FestManagerApp extends Application {

    private DadosSistema dados;
    private RepositorioArquivo repositorio;

    @Override
    public void start(Stage palco) {
        repositorio = new RepositorioArquivo("dados/festmanager.dat");
        try {
            dados = repositorio.carregar();
        } catch (PersistenciaException e) {
            Util.erro("Não foi possível carregar os dados: " + e.getMessage() + "\nO sistema iniciará vazio.");
            dados = new DadosSistema();
        }

        TabPane abas = new TabPane();
        abas.getTabs().addAll(
                new TelaEventos(dados),
                new TelaPessoas(dados),
                new TelaAtracoes(dados),
                new TelaProgramacao(dados),
                new TelaVendas(dados),
                new TelaCheckIn(dados),
                new TelaCancelamento(dados));

        abas.getSelectionModel().selectedItemProperty().addListener((obs, antiga, nova) -> {
            if (nova instanceof TelaBase) {
                ((TelaBase) nova).atualizar();
            }
        });
        if (abas.getTabs().get(0) instanceof TelaBase) {
            ((TelaBase) abas.getTabs().get(0)).atualizar();
        }

        Button btnSalvar = new Button("Salvar dados");
        btnSalvar.setOnAction(e -> {
            if (salvar()) {
                Util.info("Dados salvos.");
            }
        });
        HBox barra = new HBox(btnSalvar);
        barra.setPadding(new Insets(8));

        BorderPane raiz = new BorderPane();
        raiz.setTop(barra);
        raiz.setCenter(abas);

        palco.setOnCloseRequest(e -> salvar());
        palco.setTitle("FestManager");
        palco.setScene(new Scene(raiz, 950, 700));
        palco.show();
    }

    private boolean salvar() {
        try {
            repositorio.salvar(dados);
            return true;
        } catch (PersistenciaException e) {
            Util.erro("Erro ao salvar: " + e.getMessage());
            return false;
        }
    }
}
