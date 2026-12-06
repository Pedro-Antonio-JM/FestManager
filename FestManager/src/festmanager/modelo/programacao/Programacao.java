package festmanager.modelo.programacao;
import festmanager.excecoes.ConflitoHorarioException;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;

public class Programacao implements Serializable {

    private ArrayList<Agendamento> agendamentos;

    public Programacao(){
        this.agendamentos = new ArrayList<Agendamento>();
    }

    public boolean atracaoOcupada (Agendamento novo){
        for (Agendamento agendamento : agendamentos){
            if (agendamento.atracaoSimultanea(novo) == true){
                return true;
            }
        }
        return false;
    }

    public boolean temConflito (Agendamento novo){
        for (Agendamento a : this.agendamentos){
            if (novo.sobrepoe(a)){ return true;}
        }
        return false;
    }

    public void adicionar (Agendamento novo) throws ConflitoHorarioException {
        if (this.temConflito(novo)){
            throw new ConflitoHorarioException("Conflito de horário em "+ novo.getEspaco().getNome() +" às "+novo.getInicio()+".");
        }else if (this.atracaoOcupada(novo)) {
            throw new ConflitoHorarioException("A atração " + novo.getAtracao().getNome() + " já está agendada nesse horário em outro espaço.");
        }else{
            this.agendamentos.add(novo);
        }
    }

    public void remover (Agendamento novo){
        this.agendamentos.remove(novo);
    }

    public ArrayList<Agendamento> getGrade (){
        ArrayList<Agendamento> grade = new ArrayList<Agendamento>(this.agendamentos);
        Collections.sort(grade);
        return grade;
    }
}
