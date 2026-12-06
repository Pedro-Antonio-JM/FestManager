package festmanager.modelo.espacos;

import festmanager.enums.AreaAcesso;

import java.io.Serializable;

public abstract class Espaco implements Serializable {

    private int id;
    private String nome;
    private int capacidade;
    private AreaAcesso areaAcesso;
    private int publicoPresente;

    public int getId (){return this.id;}
    public String getNome (){return this.nome;} public void setNome(String nome){ this.nome = nome;}
    public int getCapacidade (){return this.capacidade;} public void setCapacidade(int capacidade){ this.capacidade = capacidade;}
    public AreaAcesso getAreaAcesso (){return this.areaAcesso;}
    public int getPublicoPresente (){return this.publicoPresente;}

    public Espaco(int id, String nome, int capacidade, AreaAcesso areaAcesso) {
        this.id = id;
        this.nome = nome;
        this.capacidade = capacidade;
        this.areaAcesso = areaAcesso;
        this.publicoPresente = 0;
    }

    public boolean estaLotado(){
        boolean retorno = (this.publicoPresente >= this.capacidade) ? true : false;
        return retorno;
    }

    public boolean atingiuAlerta (){
        boolean retorno = (this.publicoPresente >= (0.9 *  this.capacidade)) ? true : false;
        return retorno;
    }

    public void registrarEntrada (){
        this.publicoPresente = (this.publicoPresente < this.capacidade) ? this.publicoPresente + 1 :  this.publicoPresente;
    }

    public abstract String getTipo ();


}