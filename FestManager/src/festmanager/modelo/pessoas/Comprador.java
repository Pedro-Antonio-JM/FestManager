package festmanager.modelo.pessoas;
import festmanager.modelo.ingressos.Ingresso;
import java.util.ArrayList;

public class Comprador extends Pessoa {

    private ArrayList<Ingresso> historico = new ArrayList<Ingresso>();
    public ArrayList<Ingresso> getHistorico() { return  historico; }

    private String cpf;
    public String getCpf(){
        return cpf;
    }
    public void setCpf(String cpf){
        this.cpf = cpf;
    }

    public Comprador(int id, String nome,String email, String cpf){
        super(id ,nome ,email);
        this.cpf = cpf;
    }

    @Override
    public boolean podeCadastrarEvento() {
        return false;
    }
    @Override
    public boolean podeEmitirCortesia() {
        return false;
    }
    @Override
    public boolean podeFazerCheckin() {
        return false;
    }

    public void adicionarIngresso(Ingresso ingresso){
        historico.add(ingresso);
    }
}
