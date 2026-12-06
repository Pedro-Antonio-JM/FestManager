package festmanager.modelo.ingressos;

import java.io.Serializable;

public class Lote implements Serializable {
//sem sets ,pois os valores sao alterados com metodos.
    private int numero;
    public int getNumero() {
        return this.numero;
    }

    //total de ingressos no lote.
    private int capacidade;
    public int getCapacidade() {
        return this.capacidade;
    }

    private double preco;
    public double getPreco() {
        return this.preco;
    }

    //Se refere a todos os ingressos.
    private int vendidos;
    public int getVendidos() {
        return this.vendidos;
    }

    //Se refere a somente meias.
    private int meiasVendidas;
    public int getMeiasVendidas() {
        return  this.meiasVendidas;
    }

    public Lote(int numero ,int capacidade ,double preco){
        this.numero = numero;
        this.capacidade = capacidade;
        this.preco = preco;
    }

    public boolean temVaga(){
        boolean temVaga = false;
        if (this.vendidos < this.capacidade) {
            temVaga = true;
        }
        return temVaga;
    }

    public boolean podeVenderMeia(){
        boolean podeVenderMeia = false;
        if((this.meiasVendidas +1) <= 0.40 * this.capacidade){
            podeVenderMeia = true;
        }
        return podeVenderMeia;
    }

    public void reservarVaga() {
        if (temVaga()) {
            this.vendidos++;
        }
    }

    public void devolverVaga() {
        if (this.vendidos > 0) {
            this.vendidos--;
        }
    }

    public void reservarMeia() {
        if (podeVenderMeia() && temVaga()) {
            this.vendidos++;
            this.meiasVendidas++;
        }
    }

    public void devolverMeia() {
        if (this.meiasVendidas > 0) {
            this.meiasVendidas--;
            this.vendidos--;
        }
    }
}
