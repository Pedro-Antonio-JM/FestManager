package festmanager.modelo.programacao;
import java.util.ArrayList;
import java.util.Collections;

public class Programacao {

    private ArrayList<Agendamento> agendamentos;

    public Programacao(){
        this.agendamentos = new ArrayList<Agendamento>();
    }

    public boolean temConflito (Agendamento novo){
        for (Agendamento a : this.agendamentos){
            if (novo.sobrepoe(a) == true){ return true;}
        }
        return false;
    }

    public boolean adicionar (Agendamento novo){
        if (this.temConflito(novo)){
            return false;
        }else {
            this.agendamentos.add(novo);
            return true;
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
