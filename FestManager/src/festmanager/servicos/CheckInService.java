package festmanager.servicos;
import festmanager.enums.StatusIngresso;
import festmanager.modelo.espacos.Espaco;
import festmanager.modelo.ingressos.Ingresso;
import festmanager.modelo.operacoes.CheckIn;
import festmanager.modelo.pessoas.Pessoa;

import java.util.ArrayList;

public class CheckInService {
    private ArrayList<CheckIn> historico;

    public ArrayList<CheckIn> getHistorico() {
        return historico;
    }

    public CheckInService() {
        this.historico = new ArrayList<CheckIn>();
    }

    public CheckIn registrar(Pessoa operador, Ingresso ingresso, Espaco espaco) {
        boolean ver1 = operador.podeFazerCheckin();
        boolean ver2 = (ingresso.getStatusIngresso() == StatusIngresso.VALIDO) ? true : false;
        boolean ver3 = (ingresso.permiteAcesso(espaco.getAreaAcesso()) == true) ? true : false;
        boolean ver4 = (espaco.estaLotado() == false) ? true : false;

        if (ver1 && ver2 && ver3 && ver4) {
            ingresso.utilizar();
            espaco.registrarEntrada();
            CheckIn checkin = new CheckIn(ingresso, espaco);
            this.historico.add(checkin);
            return checkin;
        } else {
            return null;
        }
    }

}