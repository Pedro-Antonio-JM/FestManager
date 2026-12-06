package festmanager.modelo.atracoes;

import java.io.Serial;
import java.io.Serializable;

public abstract class Atracao implements Serializable {

    private int id;
    private String nome;
    private int duracaoMin;
    private double custo;

    public int getId(){return id;}
    public String getNome(){return nome;}
    public void setNome(String nome){this.nome = nome;}
    public int getDuracaoMin(){return duracaoMin;}
    public void setDuracaoMin(int duracao){this.duracaoMin = duracao;}
    public double getCusto(){return custo;}
    public void setCusto(double custo){this.custo = custo;}

    public Atracao(int id, String nome, int duracaoMin, double custo){
        this.id = id;
        this.nome = nome;
        this.duracaoMin = duracaoMin;
        this.custo = custo;
    }

    public abstract double getCustoTotal();

    public abstract String getTipo ();
}
