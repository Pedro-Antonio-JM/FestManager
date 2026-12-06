package festmanager;

import festmanager.enums.AreaAcesso;
import festmanager.excecoes.ConflitoHorarioException;
import festmanager.modelo.atracoes.Palestra;
import festmanager.modelo.atracoes.Show;
import festmanager.modelo.espacos.Palco;
import festmanager.modelo.espacos.Tenda;
import festmanager.modelo.programacao.Agendamento;
import festmanager.modelo.programacao.Programacao;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Main {

    // Evita repetir o try/catch em cada teste
    static void tentarAdicionar(Programacao programacao, Agendamento agendamento) {
        try {
            programacao.adicionar(agendamento);
        } catch (ConflitoHorarioException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {

        // Espaços
        Palco palco = new Palco(1, "Palco-01", 150, AreaAcesso.GERAL);
        Tenda tenda = new Tenda(2, "Tenda-01", 50, AreaAcesso.GERAL);

        // Atrações (todas de 60 minutos)
        Show show = new Show(1, "Show-01", 60, 1200, "Oruam", 2500);
        Palestra palestraA = new Palestra(2, "Palestra-A", 60, 500, "Pablo");
        Palestra palestraB = new Palestra(3, "Palestra-B", 60, 500, "Ana");

        // Horários (mesmo dia, variando hora e minuto)
        LocalDateTime as20h00 = LocalDateTime.of(2026, 12, 5, 20, 0);
        LocalDateTime as20h30 = LocalDateTime.of(2026, 12, 5, 20, 30);
        LocalDateTime as21h00 = LocalDateTime.of(2026, 12, 5, 21, 0);

        Programacao programacao = new Programacao();

        // 1. Entra
        tentarAdicionar(programacao, new Agendamento(show, palco, as20h00));
        // 2. Conflito: mesmo palco, sobrepõe o show
        tentarAdicionar(programacao, new Agendamento(palestraA, palco, as20h30));
        // 3. Entra: começa quando o show termina
        tentarAdicionar(programacao, new Agendamento(palestraA, palco, as21h00));
        // 4. Entra: outro espaço
        tentarAdicionar(programacao, new Agendamento(palestraB, tenda, as20h30));

        System.out.println();

        ArrayList<Agendamento> grade = programacao.getGrade();
        for (Agendamento a : grade) {
            System.out.println(a.getInicio() + " " + a.getEspaco().getNome()
                    + " " + a.getAtracao().getNome());
        }
    }
}