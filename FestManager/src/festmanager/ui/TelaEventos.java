package festmanager.ui;

import festmanager.enums.AreaAcesso;
import festmanager.modelo.espacos.AreaGastronomica;
import festmanager.modelo.espacos.Espaco;
import festmanager.modelo.espacos.Palco;
import festmanager.modelo.espacos.Tenda;
import festmanager.modelo.evento.Evento;
import festmanager.modelo.ingressos.Lote;
import festmanager.persistencia.DadosSistema;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class TelaEventos extends TelaBase {

    private TextField tfNome = new TextField();
    private TextField tfLocal = new TextField();
    private TextField tfCapacidade = new TextField();
    private DatePicker dpInicio = new DatePicker();
    private DatePicker dpFim = new DatePicker();

    private ComboBox<Evento> cbEvento = Util.<Evento>combo(ev -> ev.getNome());

    private TextField tfLoteCapacidade = new TextField();
    private TextField tfLotePreco = new TextField();

    private ComboBox<String> cbTipoEspaco = new ComboBox<String>();
    private TextField tfEspNome = new TextField();
    private TextField tfEspCapacidade = new TextField();
    private ComboBox<AreaAcesso> cbArea = new ComboBox<AreaAcesso>();

    private TextArea resumo = new TextArea();

    public TelaEventos(DadosSistema dados) {
        super("Eventos", dados);

        cbTipoEspaco.getItems().addAll("Palco", "Tenda", "Área Gastronômica");
        cbArea.getItems().addAll(AreaAcesso.values());
        resumo.setEditable(false);
        resumo.setPrefRowCount(10);

        GridPane formEvento = Util.formulario();
        Util.linha(formEvento, 0, "Nome", tfNome);
        Util.linha(formEvento, 1, "Local", tfLocal);
        Util.linha(formEvento, 2, "Capacidade total", tfCapacidade);
        Util.linha(formEvento, 3, "Início", dpInicio);
        Util.linha(formEvento, 4, "Fim", dpFim);
        Button btnEvento = new Button("Criar evento");
        btnEvento.setOnAction(e -> criarEvento());

        GridPane formLote = Util.formulario();
        Util.linha(formLote, 0, "Capacidade do lote", tfLoteCapacidade);
        Util.linha(formLote, 1, "Preço base", tfLotePreco);
        Button btnLote = new Button("Adicionar lote");
        btnLote.setOnAction(e -> criarLote());

        GridPane formEspaco = Util.formulario();
        Util.linha(formEspaco, 0, "Tipo", cbTipoEspaco);
        Util.linha(formEspaco, 1, "Nome", tfEspNome);
        Util.linha(formEspaco, 2, "Capacidade", tfEspCapacidade);
        Util.linha(formEspaco, 3, "Área de acesso", cbArea);
        Button btnEspaco = new Button("Adicionar espaço");
        btnEspaco.setOnAction(e -> criarEspaco());

        cbEvento.setOnAction(e -> mostrarResumo());

        VBox raiz = new VBox(10,
                new Label("NOVO EVENTO"), formEvento, btnEvento,
                new Separator(),
                new Label("EVENTO SELECIONADO (para lotes e espaços)"), cbEvento,
                new Label("Novo lote"), formLote, btnLote,
                new Label("Novo espaço"), formEspaco, btnEspaco,
                new Separator(),
                resumo);
        raiz.setPadding(new Insets(15));

        ScrollPane rolagem = new ScrollPane(raiz);
        rolagem.setFitToWidth(true);
        setContent(rolagem);
    }

    private void criarEvento() {
        if (tfNome.getText().isBlank() || dpInicio.getValue() == null || dpFim.getValue() == null) {
            Util.erro("Preencha o nome e as datas do evento.");
            return;
        }
        if (dpFim.getValue().isBefore(dpInicio.getValue())) {
            Util.erro("A data final não pode ser anterior à data inicial.");
            return;
        }
        try {
            int capacidade = Util.inteiro(tfCapacidade.getText());
            Evento evento = new Evento(dados.gerarId(), tfNome.getText().trim(),
                    dpInicio.getValue(), dpFim.getValue(), tfLocal.getText().trim(), capacidade);
            dados.getEventos().add(evento);
            tfNome.clear();
            tfLocal.clear();
            tfCapacidade.clear();
            dpInicio.setValue(null);
            dpFim.setValue(null);
            atualizar();
            cbEvento.setValue(evento);
        } catch (Exception ex) {
            Util.tratar(ex);
        }
    }

    private void criarLote() {
        Evento evento = cbEvento.getValue();
        if (evento == null) {
            Util.erro("Selecione um evento.");
            return;
        }
        try {
            int capacidade = Util.inteiro(tfLoteCapacidade.getText());
            double preco = Util.numero(tfLotePreco.getText());
            Lote lote = new Lote(evento.getLotes().size() + 1, capacidade, preco);
            evento.adicionarLote(lote);
            tfLoteCapacidade.clear();
            tfLotePreco.clear();
            mostrarResumo();
        } catch (Exception ex) {
            Util.tratar(ex);
        }
    }

    private void criarEspaco() {
        Evento evento = cbEvento.getValue();
        String tipo = cbTipoEspaco.getValue();
        AreaAcesso area = cbArea.getValue();
        if (evento == null || tipo == null || area == null || tfEspNome.getText().isBlank()) {
            Util.erro("Selecione o evento, o tipo e a área, e informe o nome do espaço.");
            return;
        }
        try {
            int capacidade = Util.inteiro(tfEspCapacidade.getText());
            int id = dados.gerarId();
            String nome = tfEspNome.getText().trim();
            Espaco espaco;
            if (tipo.equals("Palco")) {
                espaco = new Palco(id, nome, capacidade, area);
            } else if (tipo.equals("Tenda")) {
                espaco = new Tenda(id, nome, capacidade, area);
            } else {
                espaco = new AreaGastronomica(id, nome, capacidade, area);
            }
            evento.adicionarEspaco(espaco);
            tfEspNome.clear();
            tfEspCapacidade.clear();
            mostrarResumo();
        } catch (Exception ex) {
            Util.tratar(ex);
        }
    }

    private void mostrarResumo() {
        Evento evento = cbEvento.getValue();
        if (evento == null) {
            resumo.setText("");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(evento.getNome()).append(" - ").append(evento.getLocal()).append("\n");
        sb.append("Período: ").append(evento.getDataInicio()).append(" a ").append(evento.getDataFim()).append("\n");
        sb.append("Vendidos: ").append(evento.getTotalVendido()).append(" de ").append(evento.getCapacidadeTotal()).append("\n\n");
        sb.append("Lotes:\n");
        for (Lote lote : evento.getLotes()) {
            sb.append("  Lote ").append(lote.getNumero()).append(": ")
                    .append(lote.getVendidos()).append("/").append(lote.getCapacidade())
                    .append(" a R$ ").append(lote.getPreco()).append("\n");
        }
        sb.append("\nEspaços:\n");
        for (Espaco espaco : evento.getEspacos()) {
            sb.append("  ").append(espaco.getTipo()).append(" ").append(espaco.getNome())
                    .append(" (").append(espaco.getAreaAcesso()).append("): ")
                    .append(espaco.getPublicoPresente()).append("/").append(espaco.getCapacidade()).append("\n");
        }
        resumo.setText(sb.toString());
    }

    @Override
    public void atualizar() {
        Util.recarregar(cbEvento, dados.getEventos());
        mostrarResumo();
    }
}
