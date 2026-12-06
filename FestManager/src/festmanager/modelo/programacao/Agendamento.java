package festmanager.modelo.programacao;
import festmanager.modelo.atracoes.Atracao;
import festmanager.modelo.espacos.Espaco;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Agendamento implements Comparable<Agendamento>, Serializable {

    private Atracao atracao;
    private Espaco espaco;
    private LocalDateTime inicio;

    public Atracao getAtracao() {return atracao;}
    public Espaco getEspaco() {return espaco;}
    public LocalDateTime getInicio() {return inicio;}

    public Agendamento(Atracao atracao, Espaco espaco, LocalDateTime inicio) {
        this.atracao = atracao;
        this.espaco = espaco;
        this.inicio = inicio;
    }

    public LocalDateTime getFim (){
        return inicio.plusMinutes(atracao.getDuracaoMin());
    }

    private boolean cruzaHorario(Agendamento outro){
        boolean retorno = false;
        if ((this.inicio.isBefore(outro.getFim())) && (this.getFim().isAfter(outro.inicio))) {
            retorno = true;
        }
        return retorno;
    }

    public boolean atracaoSimultanea (Agendamento outro){
        boolean ver; boolean mesmaAtracao;
        ver = this.cruzaHorario(outro);
        mesmaAtracao = (this.atracao.getId() == outro.atracao.getId()) ? true:false;
        return ver && mesmaAtracao;
    }

    public boolean sobrepoe (Agendamento outro){
        boolean ver; boolean mesmoEspaco;
        ver = this.cruzaHorario(outro);
        mesmoEspaco = (this.espaco.getId() == outro.espaco.getId()) ? true : false;

        return  ver && mesmoEspaco;
    }

    @Override
    public int compareTo (Agendamento outro){
        int comp = this.inicio.compareTo(outro.getInicio());

        if (comp != 0) return comp;

        return this.getEspaco().getNome().compareTo(outro.getEspaco().getNome());
    }
}
