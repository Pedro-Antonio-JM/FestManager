package festmanager.modelo.documentos;

public class CPF implements Documento{

    private String numero;
    public CPF(String numero){ this.numero = numero;}

    @Override
    public String getNumero(){
        return this.numero;
    }
    @Override
    public boolean verificarDocumento(){
        boolean verificacao = false;
        String numero = this.numero.replaceAll("[^A-Za-z0-9]", "");
        if(numero.length() == 11){ verificacao = true;}
        return verificacao;
    }

}
