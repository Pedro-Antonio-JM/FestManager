package festmanager.servicos;
import festmanager.excecoes.DocumentoInvalidoException;
import festmanager.excecoes.LotacaoEsgotadaException;
import festmanager.excecoes.PermissaoNegadaException;
import festmanager.modelo.documentos.Documento;
import festmanager.modelo.evento.Evento;
import festmanager.modelo.ingressos.*;
import festmanager.modelo.pessoas.Comprador;
import festmanager.modelo.pessoas.Pessoa;

import java.io.Serializable;
import java.util.ArrayList;

public class VendaService implements Serializable {

    private int proximoCodigo;
    private ArrayList<Ingresso> ingressosVendidos;

    public ArrayList<Ingresso> getIngressosVendidos() {
        return this.ingressosVendidos;
    }

    public VendaService() {
        this.ingressosVendidos = new ArrayList<Ingresso>();
        this.proximoCodigo = 1;
    }

    private Lote proximoLoteComVaga(Evento evento) {
        Lote lote = null;
        for (Lote l : evento.getLotes()) {
            if (l.temVaga()) {
                lote = l;
                break;
            }
        }
        return lote;
    }

    private Lote proximoLoteParaMeia(Evento evento) {
        Lote lote = null;
        for (Lote l : evento.getLotes()) {
            if ((l.temVaga()) && (l.podeVenderMeia())) {
                lote = l;
                break;
            }
        }
        return lote;
    }

    private String gerarCodigo() {
        String codigo = "ING-" + this.proximoCodigo;
        this.proximoCodigo++;
        return codigo;
    }

    public Ingresso buscarPorCodigo (String codigo){
        Ingresso ingresso = null;
        for (Ingresso i : this.ingressosVendidos){
            if (i.getCodigo().equals(codigo)){
                ingresso = i;
                break;
            }
        }
        return ingresso;
    }

    public Ingresso venderPista(Evento evento, Comprador comprador) throws LotacaoEsgotadaException {
        if (evento.temVagaNoEvento()) {
            Lote proxLote = this.proximoLoteComVaga(evento);
            if (proxLote == null) {
                throw new LotacaoEsgotadaException("Evento " + evento.getNome() + " lotado.");
            }
            proxLote.reservarVaga();
            Pista pista = new Pista(this.gerarCodigo(), comprador, proxLote);
            comprador.adicionarIngresso(pista);
            this.ingressosVendidos.add(pista);
            return pista;
        } else {
            throw new LotacaoEsgotadaException("Evento " + evento.getNome() + " lotado.");
        }
    }

    public Ingresso venderVip(Evento evento, Comprador comprador) throws LotacaoEsgotadaException {
        if (evento.temVagaNoEvento()) {
            Lote proxLote = this.proximoLoteComVaga(evento);
            if (proxLote == null) {
                throw new LotacaoEsgotadaException("Evento " + evento.getNome() + " lotado.");
            }
            proxLote.reservarVaga();
            Vip vip = new Vip(this.gerarCodigo(), comprador, proxLote);
            comprador.adicionarIngresso(vip);
            this.ingressosVendidos.add(vip);
            return vip;
        } else {
            throw new LotacaoEsgotadaException("Evento " + evento.getNome() + " lotado.");
        }
    }

    public Ingresso venderCamarote(Evento evento, Comprador comprador) throws LotacaoEsgotadaException {
        if (evento.temVagaNoEvento()) {
            Lote proxLote = this.proximoLoteComVaga(evento);
            if (proxLote == null) {
                throw new LotacaoEsgotadaException("Evento " + evento.getNome() + " lotado.");
            }
            proxLote.reservarVaga();
            Camarote camarote = new Camarote(this.gerarCodigo(), comprador, proxLote);
            comprador.adicionarIngresso(camarote);
            this.ingressosVendidos.add(camarote);
            return camarote;
        } else {
            throw new LotacaoEsgotadaException("Evento " + evento.getNome() + " lotado.");
        }
    }

    public Ingresso venderMeia(Evento evento, Comprador comprador, Documento documento) throws LotacaoEsgotadaException, DocumentoInvalidoException {
        if (evento.temVagaNoEvento()) {
            if (documento.verificarDocumento()) {
                Lote proxLote = this.proximoLoteParaMeia(evento);
                if (proxLote != null) {
                    proxLote.reservarMeia();
                    MeiaEntrada meia = new MeiaEntrada(this.gerarCodigo(), comprador, proxLote, documento);
                    this.ingressosVendidos.add(meia);
                    comprador.adicionarIngresso(meia);
                    return meia;
                } else {
                    throw new LotacaoEsgotadaException("Evento " + evento.getNome() + " sem vaga para meia.");
                }
            } else {
                throw new DocumentoInvalidoException("Documento inválido.");
            }
        } else {
            throw new LotacaoEsgotadaException("Evento " + evento.getNome() + " lotado.");
        }
    }

    public Ingresso emitirCortesia (Evento evento, Comprador comprador, Pessoa emissor) throws PermissaoNegadaException, LotacaoEsgotadaException {
        if (emissor.podeEmitirCortesia()) {
            if (evento.temVagaNoEvento()) {
                Lote proxLote = this.proximoLoteComVaga(evento);
                if (proxLote == null) {
                    throw new LotacaoEsgotadaException("Evento " + evento.getNome() + " lotado.");
                }
                proxLote.reservarVaga();
                Cortesia cortesia = new Cortesia(this.gerarCodigo(), comprador, proxLote);
                comprador.adicionarIngresso(cortesia);
                this.ingressosVendidos.add(cortesia);
                return cortesia;
            } else {
                throw new LotacaoEsgotadaException("Evento " + evento.getNome() + " lotado.");
            }
        } else {
            throw new PermissaoNegadaException("Permissão para " + emissor.getNome() + " negada.");
        }
    }

}

