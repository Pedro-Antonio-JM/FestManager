package festmanager.ui;

import festmanager.modelo.evento.Evento;
import festmanager.modelo.pessoas.Pessoa;
import festmanager.persistencia.DadosSistema;
import festmanager.servicos.CancelamentoService;
import festmanager.servicos.ReembolsoPadrao;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

import java.time.LocalDate;

public class TelaCancelamento extends TelaBase {

    private CancelamentoService cancelamentos;

    private ComboBox<Evento> cbEvento = Util.<Evento>combo(ev -> ev.getNome());
    private ComboBox<Pessoa> cbSolicitante = Util.<Pessoa>combo(p -> Util.descrever(p));
    private TextField tfCodigo = new TextField();
    private DatePicker dpHoje = new DatePicker(LocalDate.now());
    private Label resultado = new Label("");

    public TelaCancelamento(DadosSistema dados) {
        super("Cancelamento", dados);

        this.cancelamentos = new CancelamentoService(dados.getVendaService(), new ReembolsoPadrao());

        GridPane form = Util.formulario();
        Util.linha(form, 0, "Evento", cbEvento);
        Util.linha(form, 1, "Solicitante", cbSolicitante);
        Util.linha(form, 2, "Código do ingresso", tfCodigo);
        Util.linha(form, 3, "Data de hoje", dpHoje);

        Button btnCancelar = new Button("Cancelar ingresso");
        btnCancelar.setOnAction(e -> cancelar());

        VBox raiz = new VBox(10, new Label("CANCELAMENTO E REEMBOLSO"), form, btnCancelar, resultado);
        raiz.setPadding(new Insets(15));
        setContent(raiz);
    }

    private void cancelar() {
        Evento evento = cbEvento.getValue();
        Pessoa solicitante = cbSolicitante.getValue();
        if (evento == null || solicitante == null || tfCodigo.getText().isBlank() || dpHoje.getValue() == null) {
            Util.erro("Selecione o evento e o solicitante, e informe o código e a data.");
            return;
        }
        try {
            double reembolso = cancelamentos.cancelar(solicitante, tfCodigo.getText().trim(),
                    evento, dpHoje.getValue());
            resultado.setText("Ingresso " + tfCodigo.getText().trim() + " cancelado. Reembolso: R$ "
                    + String.format("%.2f", reembolso));
            tfCodigo.clear();
        } catch (Exception ex) {
            resultado.setText("");
            Util.tratar(ex);
        }
    }

    @Override
    public void atualizar() {
        Util.recarregar(cbEvento, dados.getEventos());
        Util.recarregar(cbSolicitante, dados.getPessoas());
    }
}
