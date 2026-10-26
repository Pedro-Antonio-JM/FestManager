package festmanager;

import festmanager.enums.FuncaoStaff;
import festmanager.modelo.ingressos.*;
import festmanager.modelo.pessoas.Administrador;
import festmanager.modelo.pessoas.Comprador;
import festmanager.modelo.pessoas.Pessoa;
import festmanager.modelo.pessoas.Staff;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Administrador pedro = new Administrador(01, "Pedro", "Pedro200@gmail.com");
        Staff ricardo = new Staff(02, "Ricardo", "Ricardo200@gmail.com", FuncaoStaff.PRODUCAO);
        Comprador leo = new Comprador(03, "Leo", "Leo@gmail.com", "123-123-12");

        Pessoa[] presentes = {pedro, ricardo, leo};

//        for(Pessoa p : presentes){
//            System.out.println(p.podeFazerCheckin());
//        }
//
//
        Lote lote0 = new Lote(01, 100, 100.0);
        ArrayList<Ingresso> ingressos = new ArrayList<Ingresso>();
        Vip camarote = new Vip("CAM0001" ,leo ,lote0);
        System.out.println(camarote.calcularValor());



    }
}