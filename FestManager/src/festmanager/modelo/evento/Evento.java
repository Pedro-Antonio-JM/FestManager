package festmanager.modelo.evento;

import festmanager.excecoes.ConflitoHorarioException;
import festmanager.modelo.espacos.Espaco;
import festmanager.modelo.ingressos.Lote;
import festmanager.modelo.programacao.Agendamento;
import festmanager.modelo.programacao.Programacao;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;

public class Evento implements Serializable {

    private int id;
    private String nome;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private String local;
    private int capacidadeTotal;
    private ArrayList<Espaco> espacos;
    private ArrayList<Lote> lotes;
    private Programacao programacao;

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public int getCapacidadeTotal() {
        return capacidadeTotal;
    }

    public void setCapacidadeTotal(int capacidadeTotal) {
        this.capacidadeTotal = capacidadeTotal;
    }

    public Programacao getProgramacao() {return programacao;}

    public Evento(int id, String nome, LocalDate dataInicio, LocalDate dataFim, String local, int capacidadeTotal) {
        this.id = id;
        this.nome = nome;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.local = local;
        this.capacidadeTotal = capacidadeTotal;
        this.espacos = new ArrayList<Espaco>();
        this.lotes = new ArrayList<Lote>();
        this.programacao = new Programacao();
    }

    public void adicionarEspaco(Espaco e) {
        this.espacos.add(e);
    }

    public void removerEspaco(Espaco e) {
        this.espacos.remove(e);
    }

    public ArrayList<Espaco> getEspacos() {
        return this.espacos;
    }

    public void adicionarLote(Lote l) {
        this.lotes.add(l);
    }

    public void agendar(Agendamento novo) throws ConflitoHorarioException {
        LocalDate diaInicio = novo.getInicio().toLocalDate();
        LocalDate diaFim = novo.getFim().toLocalDate();

        if (diaInicio.isBefore(this.dataInicio) || diaFim.isAfter(this.dataFim)) {
            throw new ConflitoHorarioException("Agendamento fora do período do evento (de "
                    + this.dataInicio + " a " + this.dataFim + ").");
        }
        this.programacao.adicionar(novo);
    }

    public ArrayList<Lote> getLotes() {
        return this.lotes;
    }

    public int getTotalVendido() {
        int soma = 0;
        for (Lote l : lotes) {
            soma = soma + l.getVendidos();
        }
        return soma;
    }

    public boolean temVagaNoEvento(){
        boolean retorno;
        retorno = (this.getTotalVendido() < this.capacidadeTotal) ? true : false;
        return retorno;
    }
}