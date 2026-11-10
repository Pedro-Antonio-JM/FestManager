package festmanager.modelo.espacos;
import festmanager.enums.AreaAcesso;

public class Palco extends Espaco{

    public Palco (int id, String nome, int capacidade, AreaAcesso areaAcesso){
        super(id ,nome ,capacidade ,areaAcesso);
    }

    @Override
    public String getTipo (){
        return "Palco";
    }
}
