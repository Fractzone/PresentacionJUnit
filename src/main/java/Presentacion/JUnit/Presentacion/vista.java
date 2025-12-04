package Presentacion.JUnit.Presentacion;

import Presentacion.JUnit.Ecepciones.NotaNoValida;
import Presentacion.JUnit.Negocio.NotasDTO;
import Presentacion.JUnit.Negocio.Service;

public class vista {

    private final Service service;

    public vista(Service service) {
        this.service = service;
    }

    public void ingresarNotas(NotasDTO notas){
        try{
            service.guardarNotasEstudainte(notas);
        }catch (NotaNoValida e){
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    public void mostrarNotaNecesaria(String nombreEstudiante){
        try{
            Double notaNecesaria = service.calcularNota(nombreEstudiante);
            System.out.println("La nota que necesita " + nombreEstudiante + "es " + notaNecesaria);
        }catch (NotaNoValida e){
            System.out.println("ERROR: " + e.getMessage());
        }finally {
            System.out.println("Ojala si pases la amteria :)");
        }
    }
}
