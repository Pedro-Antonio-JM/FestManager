package festmanager.modelo.pessoas;

public class Administrador extends Pessoa{

    public Administrador(int id ,String nome ,String email) {
        super(id ,nome ,email);
    }

    @Override
    public boolean podeFazerCheckin() {
        return true;
    }
    @Override
    public boolean podeEmitirCortesia() {
        return true;
    }
    @Override
    public boolean podeCadastrarEvento() {
        return true;
    }
}
