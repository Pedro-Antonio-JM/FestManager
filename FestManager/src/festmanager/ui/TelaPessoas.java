package festmanager.ui;

import festmanager.enums.FuncaoStaff;
import festmanager.modelo.pessoas.Administrador;
import festmanager.modelo.pessoas.Comprador;
import festmanager.modelo.pessoas.Pessoa;
import festmanager.modelo.pessoas.Staff;
import festmanager.persistencia.DadosSistema;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class TelaPessoas extends TelaBase {

    private ComboBox<String> cbTipo = new ComboBox<String>();
    private TextField tfNome = new TextField();
    private TextField tfEmail = new TextField();
    private TextField tfCpf = new TextField();
    private ComboBox<FuncaoStaff> cbFuncao = new ComboBox<FuncaoStaff>();
    private ListView<String> lista = new ListView<String>();

    public TelaPessoas(DadosSistema dados) {
        super("Pessoas", dados);

        cbTipo.getItems().addAll("Comprador", "Staff", "Administrador");
        cbFuncao.getItems().addAll(FuncaoStaff.values());
        tfCpf.setDisable(true);
        cbFuncao.setDisable(true);

        cbTipo.setOnAction(e -> {
            tfCpf.setDisable(!"Comprador".equals(cbTipo.getValue()));
            cbFuncao.setDisable(!"Staff".equals(cbTipo.getValue()));
        });

        GridPane form = Util.formulario();
        Util.linha(form, 0, "Tipo", cbTipo);
        Util.linha(form, 1, "Nome", tfNome);
        Util.linha(form, 2, "E-mail", tfEmail);
        Util.linha(form, 3, "CPF (comprador)", tfCpf);
        Util.linha(form, 4, "Função (staff)", cbFuncao);

        Button btnCadastrar = new Button("Cadastrar");
        btnCadastrar.setOnAction(e -> cadastrar());

        VBox raiz = new VBox(10, new Label("NOVA PESSOA"), form, btnCadastrar,
                new Label("Cadastradas"), lista);
        raiz.setPadding(new Insets(15));
        setContent(raiz);
    }

    private void cadastrar() {
        String tipo = cbTipo.getValue();
        if (tipo == null || tfNome.getText().isBlank() || tfEmail.getText().isBlank()) {
            Util.erro("Selecione o tipo e informe nome e e-mail.");
            return;
        }
        String nome = tfNome.getText().trim();
        String email = tfEmail.getText().trim();
        Pessoa pessoa;
        if (tipo.equals("Comprador")) {
            if (tfCpf.getText().isBlank()) {
                Util.erro("Informe o CPF do comprador.");
                return;
            }
            pessoa = new Comprador(dados.gerarId(), nome, email, tfCpf.getText().trim());
        } else if (tipo.equals("Staff")) {
            if (cbFuncao.getValue() == null) {
                Util.erro("Selecione a função do staff.");
                return;
            }
            pessoa = new Staff(dados.gerarId(), nome, email, cbFuncao.getValue());
        } else {
            pessoa = new Administrador(dados.gerarId(), nome, email);
        }
        dados.getPessoas().add(pessoa);
        tfNome.clear();
        tfEmail.clear();
        tfCpf.clear();
        atualizar();
    }

    @Override
    public void atualizar() {
        lista.getItems().clear();
        for (Pessoa p : dados.getPessoas()) {
            lista.getItems().add(p.getId() + " - " + Util.descrever(p) + " - " + p.getEmail());
        }
    }
}
