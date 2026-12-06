package festmanager.ui;

import festmanager.modelo.documentos.CNH;
import festmanager.modelo.documentos.CPF;
import festmanager.modelo.documentos.Documento;
import festmanager.modelo.documentos.RG;
import festmanager.modelo.evento.Evento;
import festmanager.modelo.ingressos.Ingresso;
import festmanager.modelo.operacoes.Carrinho;
import festmanager.modelo.pessoas.Comprador;
import festmanager.modelo.pessoas.Pessoa;
import festmanager.persistencia.DadosSistema;
import festmanager.servicos.VendaService;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.ArrayList;

public class  TelaVendas extends TelaBase {

    private ComboBox<Evento> cbEvento = Util.<Evento>combo(ev -> ev.getNome());
    private ComboBox<Comprador> cbComprador = Util.<Comprador>combo(c -> Util.descrever(c));
    private ComboBox<String> cbTipo = new ComboBox<String>();
    private ComboBox<String> cbDocTipo = new ComboBox<String>();
    private TextField tfDocNumero = new TextField();
    private ComboBox<Pessoa> cbEmissor = Util.<Pessoa>combo(p -> Util.descrever(p));

    private ListView<String> itens = new ListView<String>();
    private Label total = new Label("Total: R$ 0,00");

    private Carrinho carrinho;

    public TelaVendas(DadosSistema dados) {
        super("Vendas", dados);

        cbTipo.getItems().addAll("Pista", "VIP", "Camarote", "Meia-Entrada", "Cortesia");
        cbDocTipo.getItems().addAll("CPF", "RG", "CNH");
        cbDocTipo.setDisable(true);
        tfDocNumero.setDisable(true);
        cbEmissor.setDisable(true);

        cbTipo.setOnAction(e -> {
            boolean meia = "Meia-Entrada".equals(cbTipo.getValue());
            cbDocTipo.setDisable(!meia);
            tfDocNumero.setDisable(!meia);
            cbEmissor.setDisable(!"Cortesia".equals(cbTipo.getValue()));
        });

        GridPane form = Util.formulario();
        Util.linha(form, 0, "Evento", cbEvento);
        Util.linha(form, 1, "Comprador", cbComprador);
        Util.linha(form, 2, "Tipo de ingresso", cbTipo);
        Util.linha(form, 3, "Documento (meia)", cbDocTipo);
        Util.linha(form, 4, "Número do documento", tfDocNumero);
        Util.linha(form, 5, "Emitida por (cortesia)", cbEmissor);

        Button btnAdicionar = new Button("Adicionar ao carrinho");
        btnAdicionar.setOnAction(e -> adicionarAoCarrinho());
        Button btnFinalizar = new Button("Finalizar compra");
        btnFinalizar.setOnAction(e -> finalizar());

        VBox raiz = new VBox(10, new Label("VENDA DE INGRESSOS"), form,
                new HBox(10, btnAdicionar, btnFinalizar),
                new Label("Carrinho"), itens, total);
        raiz.setPadding(new Insets(15));
        setContent(raiz);
    }

    private void adicionarAoCarrinho() {
        Evento evento = cbEvento.getValue();
        Comprador comprador = cbComprador.getValue();
        String tipo = cbTipo.getValue();
        if (evento == null || comprador == null || tipo == null) {
            Util.erro("Selecione o evento, o comprador e o tipo de ingresso.");
            return;
        }
        try {
            VendaService vendas = dados.getVendaService();
            Ingresso ingresso;
            if (tipo.equals("Pista")) {
                ingresso = vendas.venderPista(evento, comprador);
            } else if (tipo.equals("VIP")) {
                ingresso = vendas.venderVip(evento, comprador);
            } else if (tipo.equals("Camarote")) {
                ingresso = vendas.venderCamarote(evento, comprador);
            } else if (tipo.equals("Meia-Entrada")) {
                ingresso = vendas.venderMeia(evento, comprador, criarDocumento());
            } else {
                Pessoa emissor = cbEmissor.getValue();
                if (emissor == null) {
                    Util.erro("Selecione quem está emitindo a cortesia.");
                    return;
                }
                ingresso = vendas.emitirCortesia(evento, comprador, emissor);
            }

            if (carrinho == null || carrinho.getComprador() != comprador) {
                carrinho = new Carrinho(dados.gerarId(), comprador);
                itens.getItems().clear();
            }
            carrinho.adicionarIngresso(ingresso);
            itens.getItems().add(ingresso.getCodigo() + " - " + tipo + " - R$ "
                    + String.format("%.2f", ingresso.calcularValor()));
            total.setText("Total: R$ " + String.format("%.2f", carrinho.getTotal()));
        } catch (Exception ex) {
            Util.tratar(ex);
        }
    }

    private Documento criarDocumento() throws Exception {
        String tipo = cbDocTipo.getValue();
        String numero = tfDocNumero.getText();
        if (tipo == null || numero.isBlank()) {
            throw new Exception("Informe o tipo e o número do documento.");
        }
        if (tipo.equals("CPF")) {
            return new CPF(numero);
        }
        if (tipo.equals("RG")) {
            return new RG(numero);
        }
        return new CNH(numero);
    }

    private void finalizar() {
        if (carrinho == null || carrinho.getIngressos().isEmpty()) {
            Util.erro("O carrinho está vazio.");
            return;
        }
        Util.info("Compra finalizada para " + carrinho.getComprador().getNome()
                + ".\nIngressos: " + carrinho.getIngressos().size()
                + "\nTotal: R$ " + String.format("%.2f", carrinho.getTotal()));
        carrinho = null;
        itens.getItems().clear();
        total.setText("Total: R$ 0,00");
    }

    @Override
    public void atualizar() {
        Util.recarregar(cbEvento, dados.getEventos());

        ArrayList<Comprador> compradores = new ArrayList<Comprador>();
        for (Pessoa p : dados.getPessoas()) {
            if (p instanceof Comprador) {
                compradores.add((Comprador) p);
            }
        }
        Util.recarregar(cbComprador, compradores);
        Util.recarregar(cbEmissor, dados.getPessoas());
    }
}
