package festmanager.modelo.pessoas;

public class Comprador extends Pessoa {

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
}
