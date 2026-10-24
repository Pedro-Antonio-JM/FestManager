package festmanager.modelo.ingressos;
import festmanager.enums.AreaAcesso;
import festmanager.modelo.pessoas.Comprador;

public class Camarote extends Ingresso{

    public Camarote(String codigo , Comprador comprador ,Lote lote) {
        super(codigo, comprador, lote);
    }

    @Override
    public double calcularValor() {
        return 2 * this.getLote().getPreco();
    }
    @Override
    public boolean permiteAcesso(AreaAcesso areaAcesso){
        return true;
    }
}
