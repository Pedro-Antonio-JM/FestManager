package festmanager.modelo.programacao;
import festmanager.modelo.atracoes.Atracao;
import festmanager.modelo.espacos.Espaco;
import java.time.LocalDateTime;

public class Agendamento implements Comparable<Agendamento> {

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

    public boolean sobrepoe (Agendamento outro){
        boolean ver1; boolean ver2; boolean mesmoEspaco;
        ver1 = (this.inicio.isBefore(outro.getFim())) ? true : false;
        ver2 = (this.getFim().isAfter(outro.inicio));
        mesmoEspaco = (this.espaco.getId() == outro.espaco.getId()) ? true : false;

        return  ver1 && ver2 && mesmoEspaco;
    }

    @Override
    public int compareTo (Agendamento outro){
        int comp = this.inicio.compareTo(outro.getInicio());

        if (comp != 0) return comp;

        return this.getEspaco().getNome().compareTo(outro.getEspaco().getNome());
    }
}
