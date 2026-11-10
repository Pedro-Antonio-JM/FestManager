package festmanager.modelo.atracoes;

public class Palestra extends Atracao{

    private String palestrante;

    public String getPalestrante() {return palestrante;}
    public void setPalestrante(String palestrante) {this.palestrante = palestrante;}

    public Palestra(int id ,String nome, int duracaoMin, double custo, String palestrante){
        super(id,nome,duracaoMin,custo);
        this.palestrante = palestrante;
    }

    @Override
    public double getCustoTotal(){
        return this.getCusto();
    }

    @Override
    public String getTipo(){
        return "Palestra";
    }
}
