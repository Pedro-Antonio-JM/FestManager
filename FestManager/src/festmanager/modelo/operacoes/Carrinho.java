package festmanager.modelo.operacoes;
import festmanager.modelo.ingressos.Ingresso;
import festmanager.modelo.pessoas.Comprador;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class Carrinho implements Serializable {
    private int id;
    private Comprador comprador;
    private ArrayList<Ingresso> ingressos;
    private LocalDateTime dataHora;

    public int getId() {
        return this.id;
    }

    public Comprador getComprador() {
        return this.comprador;
    }

    public ArrayList<Ingresso> getIngressos() {
        return this.ingressos;
    }

    public LocalDateTime getDataHora() {
        return this.dataHora;
    }

    public Carrinho(int id, Comprador comprador) {
        this.id = id;
        this.comprador = comprador;
        this.ingressos = new ArrayList<Ingresso>();
        this.dataHora = LocalDateTime.now();
    }

    public void adicionarIngresso(Ingresso i) {
        this.ingressos.add(i);
    }

    public double getTotal(){
        double soma = 0.0;
        for (Ingresso i : this.ingressos){
            soma += i.calcularValor();
        }
        return soma;
    }
}

