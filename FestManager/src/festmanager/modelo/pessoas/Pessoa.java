package festmanager.modelo.pessoas;

import java.io.Serializable;

public abstract class Pessoa implements Serializable {

    private int id;
    public int getId(){
        return this.id;
    }
    //Sem set ,pois o id nao deve ser mudado.

    private String nome;
    public String getNome(){
        return this.nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }

    private String email;
    public String getEmail(){
        return this.email;
    }
    public void setEmail(String email){
        this.email = email;
    }

    public Pessoa(int id, String nome, String email){
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    public abstract boolean podeFazerCheckin();
    public abstract boolean podeEmitirCortesia();
    public abstract boolean podeCadastrarEvento();
}
