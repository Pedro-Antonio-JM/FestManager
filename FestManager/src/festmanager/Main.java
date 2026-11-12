package festmanager;

import festmanager.enums.AreaAcesso;
import festmanager.enums.FuncaoStaff;
import festmanager.modelo.documentos.RG;
import festmanager.modelo.espacos.Palco;
import festmanager.modelo.espacos.Tenda;
import festmanager.modelo.ingressos.*;
import festmanager.modelo.pessoas.Comprador;
import festmanager.modelo.pessoas.Staff;
import festmanager.servicos.CheckInService;

public class Main {
    public static void main(String[] args) {
//        Administrador pedro = new Administrador(01, "Pedro", "Pedro200@gmail.com");
//        Staff ricardo = new Staff(02, "Ricardo", "Ricardo200@gmail.com", FuncaoStaff.PRODUCAO);
//        Comprador leo = new Comprador(03, "Leo", "Leo@gmail.com", "123-123-12");

//        Pessoa[] presentes = {pedro, ricardo, leo};

//        for(Pessoa p : presentes){
//            System.out.println(p.podeFazerCheckin());
//        }
//
//
//        Lote lote0 = new Lote(01, 100, 100.0);
//        ArrayList<Ingresso> ingressos = new ArrayList<Ingresso>();
//        Vip camarote = new Vip("CAM0001" ,leo ,lote0);
//        System.out.println(camarote.getComprador().getEmail());

//            ArrayList<Documento> documentos = new ArrayList<Documento>();
//            RG rg = new RG("0");
//            CPF cpf = new CPF("123.123.122-2");
//            CNH cnh = new CNH("987.765.432-2");
//
//            documentos.add(rg);
//            documentos.add(cpf);
//            documentos.add(cnh);
//
//            for (Documento d :  documentos) {
//                System.out.println(d.verificarDocumento());
//            }
//
        Palco palco1 = new Palco(01, "Palco-01", 2, AreaAcesso.GERAL);
        Tenda tenda = new Tenda(01234, "Tendinha", 3, AreaAcesso.GERAL);
//      Palco palco2 = new Palco(012 ,"Alco-01", 150, AreaAcesso.GERAL);
//      Tenda tenda1 = new Tenda(02 ,"Tenda-01", 50, AreaAcesso.GERAL);
//      Show show01 = new Show(03, "Show-01", 60, 1200, "Oruam", 2500);
//      Palestra palestra01 = new Palestra(04 ,"Sou Campeao" ,60 ,5000 ,"Pablo Marcal");
//      LocalDate primeiro = LocalDate.of(2026, 11, 10);
//      LocalDateTime primeiroinicio = LocalDateTime.of(2026, 11, 10, 20, 0);
//      LocalDateTime segundoinicio = LocalDateTime.of(2026, 11, 11 ,21 ,30);
//      LocalDateTime terceiroinicio = LocalDateTime.of(2026, 11, 12, 20 ,0);
//      LocalDate terceiro = LocalDate.of(2026, 11 ,12);
//      LocalDateTime quartoinicio = LocalDateTime.of(2026, 11, 13 ,20 ,0);
//
//      Agendamento agendamento01 = new Agendamento(show01, palco1, primeiroinicio);
//      Agendamento agendamento02 = new Agendamento(show01, palco1, segundoinicio);
//      Agendamento agendamento03 = new Agendamento(show01, palco2, primeiroinicio);
//      Agendamento agendamento04 = new Agendamento(show01, palco1, quartoinicio);
//      Agendamento agendamento02 = new Agendamento(palestra01, palco1, segundo);
//      Agendamento agendamento03 = new Agendamento(palestra01, palco1, terceiro);
//      Agendamento agendamento04 = new Agendamento(palestra01, tenda1, segundo);
//
//      Programacao programacao = new Programacao();
//
//      System.out.println(programacao.adicionar(agendamento01));
//      System.out.println(programacao.adicionar(agendamento02));
//      System.out.println(programacao.adicionar(agendamento03));
//      System.out.println(programacao.adicionar(agendamento04));
//      System.out.println("");
//      ArrayList<Agendamento> mygrade = programacao.getGrade();
//
//      for (Agendamento agendamento : mygrade) {
//        System.out.println(agendamento.getInicio()+" "+agendamento.getEspaco().getNome()+" "+agendamento.getAtracao().getNome());
//      }
//
//      Evento evento1 = new Evento(01, "Oficina-01", primeiro, terceiro, "UFC", 10 );
//      Lote l1 = new Lote(1 ,6, 100);
//      Lote l2 = new Lote(2, 6, 150);
//
//      evento1.getLotes().add(l1); evento1.getLotes().add(l2);
//      evento1.getEspacos().add(palco1); evento1.getEspacos().add(tenda1);
//
//      l1.reservarVaga();l1.reservarVaga();l1.reservarVaga();l1.reservarVaga();
//      l2.reservarVaga();l2.reservarVaga();l2.reservarVaga();
//
//      System.out.println(evento1.getTotalVendido());
//      System.out.println(evento1.temVagaNoEvento());
//
//      l2.reservarVaga();l2.reservarVaga();l2.reservarVaga();
//
//      System.out.println(evento1.getTotalVendido());
//      System.out.println(evento1.temVagaNoEvento());
//
//      System.out.println(evento1.getProgramacao().adicionar(agendamento01));
//      System.out.println(evento1.getProgramacao().adicionar(agendamento02));
//      System.out.println(evento1.getProgramacao().adicionar(agendamento03));
//      System.out.println(evento1.getProgramacao().adicionar(agendamento04));
//
//      ArrayList<Agendamento> mygrade = evento1.getProgramacao().getGrade();
//
//      for (Agendamento a : mygrade){System.out.println(a.getInicio()+" "+a.getFim()+" "+a.getAtracao().getNome()+" "+a.getEspaco().getNome());}
//

        RG rgPedro = new RG("021010101-10");
        Comprador pedro = new Comprador(01, "Pedro", "Pedro@gmail.com", "123-123-12");
        Staff pedrao = new Staff(02, "Pedrão", "Pedrao123@gmail.com", FuncaoStaff.PORTARIA);
        Staff pedraoSec = new Staff(03, "PedraoSec", "PeSEC@gmail.com", FuncaoStaff.SEGURANCA);
        Lote l1 = new Lote(01, 100, 100);
        Pista pista = new Pista("1", pedro, l1);
        Pista pista2 = new Pista("123", pedro, l1);
        Pista pista3 = new Pista("1234", pedro, l1);
        Pista pista4 = new Pista("1235", pedro, l1);
        Vip vip = new Vip("12", pedro, l1);
        MeiaEntrada meia = new MeiaEntrada("123", pedro, l1, rgPedro);
        Cortesia cortesia = new Cortesia("1234", pedro, l1);


        CheckInService s1 = new CheckInService();
        System.out.println(s1.registrar(pedrao, pista, palco1).getEspaco().getPublicoPresente());
        System.out.println(s1.registrar(pedrao, pista, palco1));
        System.out.println(s1.registrar(pedraoSec, pista2, palco1));
        System.out.println(s1.registrar(pedrao, pista2, tenda).getEspaco().estaLotado());
        System.out.println(s1.registrar(pedrao, pista3, palco1).getEspaco().estaLotado());
        System.out.println(s1.registrar(pedrao, pista4, palco1));


//      Carrinho carrinhoPedro = new Carrinho(01, pedro);
//
//      carrinhoPedro.adicionarIngresso(pista);
//      carrinhoPedro.adicionarIngresso(vip);
//      carrinhoPedro.adicionarIngresso(meia);
//
//      System.out.println(carrinhoPedro.getTotal());
//
//      carrinhoPedro.adicionarIngresso(cortesia);
//
//      System.out.println(carrinhoPedro.getTotal());


    }
}