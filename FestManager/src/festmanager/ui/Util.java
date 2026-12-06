package festmanager.ui;

import festmanager.modelo.pessoas.Comprador;
import festmanager.modelo.pessoas.Pessoa;
import festmanager.modelo.pessoas.Staff;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.util.StringConverter;

import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.function.Function;

public class Util {

    public static void info(String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION, mensagem);
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }

    public static void erro(String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.ERROR, mensagem);
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }

    public static void tratar(Exception e) {
        if (e instanceof NumberFormatException) {
            erro("Número inválido. Confira os campos numéricos.");
        } else if (e instanceof DateTimeParseException) {
            erro("Hora inválida. Use o formato HH:mm, por exemplo 20:30.");
        } else if (e.getMessage() == null) {
            erro("Erro inesperado: " + e);
        } else {
            erro(e.getMessage());
        }
    }

    public static int inteiro(String texto) {
        return Integer.parseInt(texto.trim());
    }

    public static double numero(String texto) {
        return Double.parseDouble(texto.trim().replace(',', '.'));
    }

    public static String descrever(Pessoa p) {
        String tipo = "Administrador";
        if (p instanceof Comprador) {
            tipo = "Comprador";
        } else if (p instanceof Staff) {
            tipo = "Staff " + ((Staff) p).getFuncao();
        }
        return p.getNome() + " (" + tipo + ")";
    }

    public static <T> ComboBox<T> combo(Function<T, String> texto) {
        ComboBox<T> combo = new ComboBox<T>();
        combo.setConverter(new StringConverter<T>() {
            @Override
            public String toString(T objeto) {
                return objeto == null ? "" : texto.apply(objeto);
            }

            @Override
            public T fromString(String s) {
                return null;
            }
        });
        return combo;
    }

    public static <T> void recarregar(ComboBox<T> combo, List<T> itens) {
        T selecionado = combo.getValue();
        combo.getItems().setAll(itens);
        if (selecionado != null && itens.contains(selecionado)) {
            combo.setValue(selecionado);
        }
    }

    public static GridPane formulario() {
        GridPane grade = new GridPane();
        grade.setHgap(10);
        grade.setVgap(8);
        return grade;
    }

    public static void linha(GridPane grade, int posicao, String rotulo, Node campo) {
        grade.add(new Label(rotulo), 0, posicao);
        grade.add(campo, 1, posicao);
    }
}
