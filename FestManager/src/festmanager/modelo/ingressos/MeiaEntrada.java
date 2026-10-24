package festmanager.modelo.ingressos;
import festmanager.enums.AreaAcesso;
import festmanager.modelo.pessoas.Comprador;

public class MeiaEntrada extends Ingresso{

    private String documento;
    public String  getDocumento() {
        return documento;
    }

    public MeiaEntrada(String codigo , Comprador comprador , Lote lote ,String documento){
        super(codigo ,comprador ,lote);
        this.documento = documento;
    }

    @Override
    public double calcularValor(){
        return 0.5 * this.getLote().getPreco();
    }
    @Override
    public boolean permiteAcesso(AreaAcesso areaAcesso){
        boolean permiteAcesso = false;
        if (areaAcesso == AreaAcesso.GERAL){
            permiteAcesso = true;
        }
        return permiteAcesso;
    }
}
