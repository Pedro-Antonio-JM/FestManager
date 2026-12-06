package festmanager.ui;

import festmanager.modelo.atracoes.Atracao;
import festmanager.modelo.espacos.Espaco;
import festmanager.modelo.evento.Evento;
import festmanager.modelo.programacao.Agendamento;
import festmanager.persistencia.DadosSistema;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class TelaProgramacao extends TelaBase {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM HH:mm");

    private ComboBox<Evento> cbEvento = Util.<Evento>combo(ev -> ev.getNome());
    private ComboBox<Atracao> cbAtracao = Util.<Atracao>combo(a -> a.getTipo() + " - " + a.getNome());
    private ComboBox<Espaco> cbEspaco = Util.<Espaco>combo(esp -> esp.getTipo() + " - " + esp.getNome());
    private DatePicker dpData = new DatePicker();
    private TextField tfHora = new TextField();
    private TextArea grade = new TextArea();

    public TelaProgramacao(DadosSistema dados) {
        super("Programação", dados);

        tfHora.setPromptText("HH:mm");
        grade.setEditable(false);

        cbEvento.setOnAction(e -> {
            atualizarEspacos();
            mostrarGrade();
        });

        GridPane form = Util.formulario();
        Util.linha(form, 0, "Evento", cbEvento);
        Util.linha(form, 1, "Atração", cbAtracao);
        Util.linha(form, 2, "Espaço", cbEspaco);
        Util.linha(form, 3, "Data", dpData);
        Util.linha(form, 4, "Hora de início", tfHora);

        Button btnAgendar = new Button("Agendar");
        btnAgendar.setOnAction(e -> agendar());

        VBox raiz = new VBox(10, new Label("NOVO AGENDAMENTO"), form, btnAgendar,
                new Label("Grade da programação (ordenada por horário e espaço)"), grade);
        raiz.setPadding(new Insets(15));
        setContent(raiz);
    }

    private void agendar() {
        Evento evento = cbEvento.getValue();
        Atracao atracao = cbAtracao.getValue();
        Espaco espaco = cbEspaco.getValue();
        if (evento == null || atracao == null || espaco == null || dpData.getValue() == null) {
            Util.erro("Selecione o evento, a atração, o espaço e a data.");
            return;
        }
        try {
            LocalTime hora = LocalTime.parse(tfHora.getText().trim());
            LocalDateTime inicio = LocalDateTime.of(dpData.getValue(), hora);
            evento.agendar(new Agendamento(atracao, espaco, inicio));
            tfHora.clear();
            mostrarGrade();
        } catch (Exception ex) {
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

    private void mostrarGrade() {
        Evento evento = cbEvento.getValue();
        if (evento == null) {
            grade.setText("");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Agendamento a : evento.getProgramacao().getGrade()) {
            sb.append(FORMATO.format(a.getInicio())).append(" - ")
                    .append(FORMATO.format(a.getFim())).append(" | ")
                    .append(a.getEspaco().getNome()).append(" | ")
                    .append(a.getAtracao().getTipo()).append(": ")
                    .append(a.getAtracao().getNome()).append("\n");
        }
        grade.setText(sb.toString());
    }

    @Override
    public void atualizar() {
        Util.recarregar(cbEvento, dados.getEventos());
        Util.recarregar(cbAtracao, dados.getAtracoes());
        atualizarEspacos();
        mostrarGrade();
    }
}
