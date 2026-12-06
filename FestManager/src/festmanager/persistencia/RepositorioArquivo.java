package festmanager.persistencia;

import festmanager.excecoes.PersistenciaException;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class RepositorioArquivo {

    private String caminho;

    public RepositorioArquivo(String caminho) {
        this.caminho = caminho;
    }

    public void salvar(DadosSistema dados) throws PersistenciaException {
        File arquivo = new File(this.caminho);
        File pasta = arquivo.getParentFile();
        if (pasta != null && !pasta.exists()) {
            pasta.mkdirs();
        }

        try (ObjectOutputStream saida = new ObjectOutputStream(new FileOutputStream(arquivo))) {
            saida.writeObject(dados);
        } catch (IOException e) {
            throw new PersistenciaException("Não foi possível salvar os dados: " + e.getMessage());
        }
    }

    public DadosSistema carregar() throws PersistenciaException {
        File arquivo = new File(this.caminho);
        if (!arquivo.exists()) {
            return new DadosSistema();
        }
        try (ObjectInputStream entrada = new ObjectInputStream(new FileInputStream(arquivo))) {
            return (DadosSistema) entrada.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new PersistenciaException("Arquivo de dados corrompido ou incompatível: " + e.getMessage());
        }
    }
}
