package festmanager.servicos;

import festmanager.interfaces.PoliticaReembolso;

public class ReembolsoPadrao implements PoliticaReembolso {

    @Override
    public double calcular (double valorPago){
        return (0.8 * valorPago);
    }
}
