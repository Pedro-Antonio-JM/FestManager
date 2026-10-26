package festmanager.modelo.documentos;

public class CNH implements Documento{

    private String numero;
    public CNH(String numero){ this.numero = numero;}

    @Override
    public String getNumero() { return this.numero;}
    @Override
    public boolean verificarDocumento() {
        String numero = this.numero.replaceAll("[^A-Za-z0-9]", "");
        boolean verificacao = false;
        if(numero.length() == 11){verificacao = true;}
        return verificacao;
    }
}
