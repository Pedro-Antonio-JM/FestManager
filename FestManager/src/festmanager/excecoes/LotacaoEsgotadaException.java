package festmanager.excecoes;

import festmanager.modelo.evento.Evento;

public class LotacaoEsgotadaException extends Exception{

    public LotacaoEsgotadaException (String mensagem){
        super(mensagem);
    }
}
