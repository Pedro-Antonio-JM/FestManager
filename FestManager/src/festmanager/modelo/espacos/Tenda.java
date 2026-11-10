package festmanager.modelo.espacos;
import festmanager.enums.AreaAcesso;

public class Tenda extends Espaco{

    public Tenda (int id, String nome, int capacidade, AreaAcesso areaAcesso){
        super(id, nome, capacidade, areaAcesso);
    }

    @Override
    public String getTipo (){
        return "Tenda";
    }
}
