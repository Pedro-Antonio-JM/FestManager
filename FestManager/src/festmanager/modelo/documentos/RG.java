package festmanager.modelo.documentos;

public class RG implements Documento {
    private String numero;
    public RG(String numero) {this.numero = numero;}

    @Override
    public String getNumero() {
        return this.numero;
    }
    @Override
    public boolean verificarDocumento() {
        String numero = this.numero.replaceAll("[^A-Za-z0-9]", "");
        boolean verificado = false;
        if (10 >= numero.length() && numero.length() >= 5) {
            verificado = true;
        }
        return verificado;
    }
}
