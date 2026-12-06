package festmanager.ui;

import festmanager.modelo.espacos.Espaco;
import festmanager.modelo.evento.Evento;
import festmanager.modelo.operacoes.CheckIn;
import festmanager.modelo.pessoas.Pessoa;
import festmanager.persistencia.DadosSistema;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

import java.time.format.DateTimeFormatter;

public class TelaCheckIn extends TelaBase {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM HH:mm:ss");

    private ComboBox<Pessoa> cbOperador = Util.<Pessoa>combo(p -> Util.descrever(p));
    private ComboBox<Evento> cbEvento = Util.<Evento>combo(ev -> ev.getNome());
    private ComboBox<Espaco> cbEspaco = Util.<Espaco>combo(esp -> esp.getTipo() + " - " + esp.getNome());
    private TextField tfCodigo = new TextField();
    private Label resultado = new Label("");
    private Label publico = new Label("");
    private TextArea historico = new TextArea();

    public TelaCheckIn(DadosSistema dados) {
        super("Check-in", dados);

        historico.setEditable(false);
        cbEvento.setOnAction(e -> atualizarEspacos());

        GridPane form = Util.formulario();
        Util.linha(form, 0, "Operador", cbOperador);
        Util.linha(form, 1, "Evento", cbEvento);
        Util.linha(form, 2, "Espaço", cbEspaco);
        Util.linha(form, 3, "Código do ingresso", tfCodigo);

        Button btnRegistrar = new Button("Registrar entrada");
        btnRegistrar.setOnAction(e -> registrar());

        VBox raiz = new VBox(10, new Label("CONTROLE DE ACESSO"), form, btnRegistrar,
                resultado, publico, new Label("Histórico de entradas"), historico);
        raiz.setPadding(new Insets(15));
        setContent(raiz);
    }

    private void registrar() {
        Pessoa operador = cbOperador.getValue();
        Espaco espaco = cbEspaco.getValue();
        if (operador == null || espaco == null || tfCodigo.getText().isBlank()) {
            Util.erro("Selecione o operador e o espaço, e informe o código do ingresso.");
            return;
        }
        try {
            CheckIn checkIn = dados.getCheckInService().registrar(operador, tfCodigo.getText().trim(), espaco);
            resultado.setText("Entrada liberada: " + checkIn.getIngresso().getCodigo()
                    + " em " + espaco.getNome());
            publico.setText("Público em " + espaco.getNome() + ": "
                    + espaco.getPublicoPresente() + "/" + espaco.getCapacidade());
            tfCodigo.clear();
            mostrarHistorico();
            if (espaco.atingiuAlerta()) {
                Util.info("Atenção: " + espaco.getNome() + " atingiu 90% da lotação.");
            }
        } catch (Exception ex) {
            resultado.setText("");
            Util.tratar(ex);
        }
    }

    private void atualizarEspacos() {
        Evento evento = cbEvento.getValue();
        if (evento == null) {
            cbEspaco.getItems().clear();
        } else {
            Util.recarregar(cbEspaco, evento.getEspacos());
        }
    }

    private void mostrarHistorico() {
        StringBuilder sb = new StringBuilder();
        for (CheckIn c : dados.getCheckInService().getHistorico()) {
            sb.append(FORMATO.format(c.getDataHora())).append(" | ")
                    .append(c.getIngresso().getCodigo()).append(" | ")
                    .append(c.getEspaco().getNome()).append("\n");
        }
        historico.setText(sb.toString());
    }

    @Override
    public void atualizar() {
        Util.recarregar(cbOperador, dados.getPessoas());
        Util.recarregar(cbEvento, dados.getEventos());
        atualizarEspacos();
        mostrarHistorico();
    }
}
