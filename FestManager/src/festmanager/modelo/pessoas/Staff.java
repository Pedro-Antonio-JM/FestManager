package festmanager.modelo.pessoas;
import festmanager.enums.FuncaoStaff;

public class Staff extends Pessoa {

    private FuncaoStaff funcao;
    public FuncaoStaff getFuncao(){
        return funcao;
    }
    public void setFuncao (FuncaoStaff funcao){
        this.funcao = funcao;
    }

    public Staff(int id ,String nome ,String email ,FuncaoStaff funcao){
        super(id ,nome ,email);
        this.funcao = funcao;
    }

    @Override
    public boolean podeFazerCheckin() {
        boolean permissao = false;
        if (this.funcao == FuncaoStaff.PORTARIA){
            permissao = true;
        }
        return permissao;
    }
    @Override
    public boolean podeCadastrarEvento()
    {
        return false;
    }
    @Override
    public boolean podeEmitirCortesia()
    {
        return false;
    }
}
