package festmanager.modelo.ingressos;
import festmanager.enums.AreaAcesso;
import festmanager.modelo.pessoas.Comprador;

public class Vip extends Ingresso{

    public Vip(String codigo , Comprador comprador , Lote lote){
        super(codigo ,comprador ,lote);
    }

    @Override
    public double calcularValor(){
        return 1.5 * this.getLote().getPreco();
    }
    @Override
    public boolean permiteAcesso(AreaAcesso areaAcesso){
        boolean permiteAcesso = false;
        if ((areaAcesso == AreaAcesso.GERAL) || (areaAcesso == AreaAcesso.VIP)){
            permiteAcesso = true;
        }
        return permiteAcesso;
    }
}
