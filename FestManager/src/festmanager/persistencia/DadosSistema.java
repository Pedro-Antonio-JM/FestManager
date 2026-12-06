package festmanager.persistencia;

import festmanager.modelo.atracoes.Atracao;
import festmanager.modelo.evento.Evento;
import festmanager.modelo.pessoas.Pessoa;
import festmanager.servicos.CheckInService;
import festmanager.servicos.VendaService;

import java.io.Serializable;
import java.util.ArrayList;

public class DadosSistema implements Serializable {

    private ArrayList<Evento> eventos;
    private ArrayList<Pessoa> pessoas;
    private ArrayList<Atracao> atracoes;
    private VendaService vendaService;
    private CheckInService checkInService;
    private int proximoId;

    public DadosSistema() {
        this.eventos = new ArrayList<>();
        this.pessoas = new ArrayList<>();
        this.atracoes = new ArrayList<>();
        this.vendaService = new VendaService();
        this.checkInService = new CheckInService(this.vendaService);
        this.proximoId = 1;
    }

    public ArrayList<Evento> getEventos(){
        return this.eventos;
    }
    public ArrayList<Pessoa> getPessoas(){
        return this.pessoas;
    }
    public ArrayList<Atracao> getAtracoes(){
        return this.atracoes;
    }
    public VendaService getVendaService (){
        return this.vendaService;
    }
    public CheckInService getCheckInService (){
        return this.checkInService;
    }

    public int gerarId() {
        proximoId++;
        return proximoId;
    }
}
