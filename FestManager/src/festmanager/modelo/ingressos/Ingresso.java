package festmanager.modelo.ingressos;
import festmanager.modelo.pessoas.Comprador;
import festmanager.enums.StatusIngresso;
import festmanager.enums.AreaAcesso;

import java.io.Serializable;

public abstract class Ingresso implements Serializable {

    private String codigo;

    public String getCodigo() {
        return this.codigo;
    }

    private Comprador comprador;

    public Comprador getComprador() {
        return this.comprador;
    }

    private Lote lote;

    public Lote getLote() {
        return this.lote;
    }

    private StatusIngresso statusIngresso;

    public StatusIngresso getStatusIngresso() {
        return this.statusIngresso;
    }

    public Ingresso(String codigo, Comprador comprador, Lote lote) {
        this.codigo = codigo;
        this.comprador = comprador;
        this.lote = lote;
        this.statusIngresso = StatusIngresso.VALIDO;
    }

    public abstract double calcularValor();
    public abstract boolean permiteAcesso(AreaAcesso areaAcesso);

    public void utilizar() {
        this.statusIngresso = StatusIngresso.UTILIZADO;
    }

    public void cancelar() {
        this.statusIngresso = StatusIngresso.CANCELADO;
    }

}


