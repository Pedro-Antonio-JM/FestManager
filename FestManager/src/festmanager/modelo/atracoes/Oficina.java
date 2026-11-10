package festmanager.modelo.atracoes;

public class Oficina extends Atracao{

    private int limiteVagas;

    public int getLimiteVagas() {return limiteVagas;}
    public void setLimiteVagas(int limiteVagas) {this.limiteVagas = limiteVagas;}

    public Oficina(int id, String nome, int duracaoMin, double custo, int limiteVagas){
        super(id,nome,duracaoMin,custo);
        this.limiteVagas = limiteVagas;
    }

    @Override
    public double getCustoTotal() {
        return this.getCusto();
    }

    @Override
    public String getTipo() {return "Oficina";}
}
