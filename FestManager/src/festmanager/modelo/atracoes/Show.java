package festmanager.modelo.atracoes;

public class Show extends Atracao{

    private String artista;
    private double cache;

    public String getArtista(){return artista;}
    public void setArtista(String artista){this.artista = artista;}
    public double getCache(){return cache;}
    public void setCache(double cache){this.cache = cache;}

    public Show(int id, String nome, int duracaoMin, double custo, String artista, double cache){
        super(id, nome, duracaoMin, custo);
        this.artista = artista;
        this.cache = cache;
    }

    @Override
    public double getCustoTotal (){
        double custoTotal = this.getCusto() + this.cache;
        return custoTotal;
    }

    @Override
    public String getTipo (){
        return "Show";
    }
}
