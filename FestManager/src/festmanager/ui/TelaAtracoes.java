package festmanager.ui;

import festmanager.modelo.atracoes.Atracao;
import festmanager.modelo.atracoes.Oficina;
import festmanager.modelo.atracoes.Palestra;
import festmanager.modelo.atracoes.Show;
import festmanager.persistencia.DadosSistema;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class TelaAtracoes extends TelaBase {

    private ComboBox<String> cbTipo = new ComboBox<String>();
    private TextField tfNome = new TextField();
    private TextField tfDuracao = new TextField();
    private TextField tfCusto = new TextField();
    private Label lbExtra = new Label("Artista / Palestrante / Vagas");
    private TextField tfExtra = new TextField();
    private TextField tfCache = new TextField();
    private ListView<String> lista = new ListView<String>();

    public TelaAtracoes(DadosSistema dados) {
        super("Atrações", dados);

        cbTipo.getItems().addAll("Show", "Palestra", "Oficina");
        tfCache.setDisable(true);

        cbTipo.setOnAction(e -> {
            String tipo = cbTipo.getValue();
            tfCache.setDisable(!"Show".equals(tipo));
            if ("Show".equals(tipo)) {
                lbExtra.setText("Artista ou banda");
            } else if ("Palestra".equals(tipo)) {
                lbExtra.setText("Palestrante");
            } else {
                lbExtra.setText("Limite de vagas");
            }
        });

        GridPane form = Util.formulario();
        Util.linha(form, 0, "Tipo", cbTipo);
        Util.linha(form, 1, "Nome", tfNome);
        Util.linha(form, 2, "Duração (minutos)", tfDuracao);
        Util.linha(form, 3, "Custo", tfCusto);
        form.add(lbExtra, 0, 4);
        form.add(tfExtra, 1, 4);
        Util.linha(form, 5, "Cachê (show)", tfCache);

        Button btnCadastrar = new Button("Cadastrar atração");
        btnCadastrar.setOnAction(e -> cadastrar());

        VBox raiz = new VBox(10, new Label("NOVA ATRAÇÃO"), form, btnCadastrar,
                new Label("Cadastradas"), lista);
        raiz.setPadding(new Insets(15));
        setContent(raiz);
    }

    private void cadastrar() {
        String tipo = cbTipo.getValue();
        if (tipo == null || tfNome.getText().isBlank() || tfExtra.getText().isBlank()) {
            Util.erro("Selecione o tipo e preencha nome e o campo específico da atração.");
            return;
        }
        try {
            int id = dados.gerarId();
            String nome = tfNome.getText().trim();
            int duracao = Util.inteiro(tfDuracao.getText());
            double custo = Util.numero(tfCusto.getText());
            Atracao atracao;
            if (tipo.equals("Show")) {
                atracao = new Show(id, nome, duracao, custo, tfExtra.getText().trim(), Util.numero(tfCache.getText()));
            } else if (tipo.equals("Palestra")) {
                atracao = new Palestra(id, nome, duracao, custo, tfExtra.getText().trim());
            } else {
                atracao = new Oficina(id, nome, duracao, custo, Util.inteiro(tfExtra.getText()));
            }
            dados.getAtracoes().add(atracao);
            tfNome.clear();
            tfDuracao.clear();
            tfCusto.clear();
            tfExtra.clear();
            tfCache.clear();
            atualizar();
        } catch (Exception ex) {
            Util.tratar(ex);
        }
    }

    @Override
    public void atualizar() {
        lista.getItems().clear();
        for (Atracao a : dados.getAtracoes()) {
            lista.getItems().add(a.getTipo() + " - " + a.getNome() + " (" + a.getDuracaoMin()
                    + " min, custo total R$ " + a.getCustoTotal() + ")");
        }
    }
}
