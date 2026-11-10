package festmanager.modelo.espacos;
import festmanager.enums.AreaAcesso;

public class AreaGastronomica extends Espaco{

    public AreaGastronomica(int id , String nome, int capacidade, AreaAcesso areaAcesso){
        super(id,nome,capacidade,areaAcesso);
    }

    @Override
    public String getTipo (){return "Área Gastronômica";}
}
