package festmanager.modelo.ingressos;
import festmanager.enums.AreaAcesso;
import festmanager.modelo.pessoas.Comprador;

public class Pista extends Ingresso{

    public Pista(String codigo, Comprador comprador ,Lote lote){
        super(codigo ,comprador ,lote);
    }

    @Override
    public double calcularValor(){
        return this.getLote().getPreco();
    }
    @Override
    public boolean permiteAcesso(AreaAcesso areaAcesso) {
        boolean permiteAcesso = false;
        if (areaAcesso == AreaAcesso.GERAL ){
            permiteAcesso = true;
        }
        return permiteAcesso;
    }
}
