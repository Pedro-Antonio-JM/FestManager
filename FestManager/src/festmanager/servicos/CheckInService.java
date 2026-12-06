package festmanager.servicos;
import festmanager.enums.StatusIngresso;
import festmanager.excecoes.AcessoNegadoException;
import festmanager.excecoes.IngressoInvalidoException;
import festmanager.excecoes.LotacaoEsgotadaException;
import festmanager.excecoes.PermissaoNegadaException;
import festmanager.modelo.espacos.Espaco;
import festmanager.modelo.ingressos.Ingresso;
import festmanager.modelo.operacoes.CheckIn;
import festmanager.servicos.VendaService;
import festmanager.modelo.pessoas.Pessoa;

import java.io.Serializable;
import java.util.ArrayList;

public class CheckInService implements Serializable {
    private ArrayList<CheckIn> historico;
    private VendaService vendaService;

    public VendaService getVendaService (){ return this.vendaService; }
    public ArrayList<CheckIn> getHistorico() {
        return historico;
    }

    public CheckInService(VendaService vendaService) {
        this.historico = new ArrayList<CheckIn>();
        this.vendaService = vendaService;
    }

    public CheckIn registrar(Pessoa operador, String codigo, Espaco espaco) throws PermissaoNegadaException, IngressoInvalidoException, AcessoNegadoException, LotacaoEsgotadaException {
        boolean ver1 = operador.podeFazerCheckin();
        if (!ver1) throw new PermissaoNegadaException("Permissão para Checkin negada - "+operador.getNome()+".");
        Ingresso ingresso = this.vendaService.buscarPorCodigo(codigo);
        if (ingresso == null){ throw new IngressoInvalidoException("Ingresso não existente.");}
        else if (ingresso.getStatusIngresso() == StatusIngresso.UTILIZADO){
            throw new IngressoInvalidoException("Ingresso já utilizado.");
        }else if (ingresso.getStatusIngresso() == StatusIngresso.CANCELADO){
            throw new IngressoInvalidoException("Ingresso cancelado.");
        }

        if (!ingresso.permiteAcesso(espaco.getAreaAcesso()))
            throw new AcessoNegadoException("Ingresso "+ingresso.getCodigo()+" não permite acesso a "+espaco.getNome()+".");
        if (espaco.estaLotado())
            throw new LotacaoEsgotadaException("O Espaço "+espaco.getNome()+" está Lotado.");

        ingresso.utilizar();
        espaco.registrarEntrada();
        CheckIn checkin = new CheckIn(ingresso, espaco);
        this.historico.add(checkin);
        return checkin;
    }
}