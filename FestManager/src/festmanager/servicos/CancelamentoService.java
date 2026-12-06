package festmanager.servicos;

import festmanager.excecoes.CancelamentoNaoPermitidoException;
import festmanager.excecoes.IngressoInvalidoException;
import festmanager.excecoes.PermissaoNegadaException;
import festmanager.interfaces.PoliticaReembolso;
import festmanager.modelo.evento.Evento;
import festmanager.modelo.ingressos.Ingresso;
import festmanager.modelo.ingressos.MeiaEntrada;
import festmanager.modelo.pessoas.Pessoa;
import festmanager.enums.StatusIngresso;
import java.time.LocalDate;

public class CancelamentoService {

    private VendaService vendaService;
    private PoliticaReembolso politicaReembolso;

    public CancelamentoService (VendaService vendaService, PoliticaReembolso politicaReembolso){
        this.vendaService = vendaService;
        this.politicaReembolso = politicaReembolso;
    }

    public double cancelar (Pessoa solicitante, String codigo, Evento evento, LocalDate hoje) throws  CancelamentoNaoPermitidoException, PermissaoNegadaException, IngressoInvalidoException {

        Ingresso ingresso = this.vendaService.buscarPorCodigo(codigo);
        if (ingresso == null) throw  new IngressoInvalidoException("Cancelamento negado - Ingresso não existente.");
        if (ingresso.getComprador().getId() != solicitante.getId()) throw new PermissaoNegadaException("Cancelamento negado - Solicitante não possui o Ingresso.");
        if (ingresso.getStatusIngresso() == StatusIngresso.CANCELADO) throw new CancelamentoNaoPermitidoException("Cancelamento negado - Ingresso já cancelado");
        if (ingresso.getStatusIngresso() == StatusIngresso.UTILIZADO) throw new CancelamentoNaoPermitidoException("Cancelamento negado - Ingresso já utilizado");
        if (hoje.plusDays(7).isAfter(evento.getDataInicio())) throw new CancelamentoNaoPermitidoException("Cancelamento negado - Fora do prazo de cancelamento.");

        ingresso.cancelar();

        if (ingresso instanceof MeiaEntrada) {
            ingresso.getLote().devolverMeia();
        } else {
            ingresso.getLote().devolverVaga();
        }

        double reembolso = this.politicaReembolso.calcular(ingresso.calcularValor());
        return reembolso;


    }
}
