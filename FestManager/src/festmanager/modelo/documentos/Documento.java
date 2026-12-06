package festmanager.modelo.documentos;

import java.io.Serializable;

public interface Documento extends Serializable {

    public String getNumero();
    public boolean verificarDocumento();
}
