package festmanager.modelo.operacoes;
import festmanager.modelo.espacos.Espaco;
import festmanager.modelo.ingressos.Ingresso;

import java.io.Serializable;
import java.time.LocalDateTime;

public class CheckIn implements Serializable {
    private Ingresso ingresso;
    private Espaco espaco;
    private LocalDateTime dataHora;

    public Ingresso getIngresso() { return ingresso; }
    public Espaco getEspaco() { return espaco; }
    public LocalDateTime getDataHora() { return dataHora; }

    public CheckIn(Ingresso ingresso, Espaco espaco) {
        this.ingresso = ingresso;
        this.espaco = espaco;
        this.dataHora = LocalDateTime.now();
    }
}
