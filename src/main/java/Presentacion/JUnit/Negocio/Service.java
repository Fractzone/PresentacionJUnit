package Presentacion.JUnit.Negocio;

import Presentacion.JUnit.Ecepciones.NotaNoValida;
import Presentacion.JUnit.Repository.IRepository;
import Presentacion.JUnit.Repository.NotasPorPorcentaje;

public class Service {

    private final IRepository storage;

    public Service(IRepository storage) {
        this.storage = storage;
    }

    public Double calcularNota(String estudiante) throws NotaNoValida {
        NotasPorPorcentaje notas = storage.buscarPorID(estudiante);
        Double aprovechamiento1 = calculoAprovechamiento(notas.getAprovechamiento1());
        Double interciclo = calculoIntercilo(notas.getInterciclo());
        Double aprovechamiento2 = calculoAprovechamiento(notas.getAprovechamiento2());

        Double llegarA60 = 60 - aprovechamiento1 - aprovechamiento2 - interciclo;
        if(llegarA60>60) throw new NotaNoValida("Error en el calculo de la nota", llegarA60);
        if(llegarA60 <12) llegarA60 = 12d;
        return llegarA60;
    }

    public void guardarNotasEstudainte(NotasDTO notasEstudiante) throws NotaNoValida{
        NotasPorPorcentaje notasEntity = toEntity(notasEstudiante);
        if(notasEntity.getAprovechamiento1() <0 || notasEntity.getAprovechamiento1()>100){
            throw new NotaNoValida("El porcentaje ingresado no es valido", notasEntity.getAprovechamiento1());
        } else if (notasEntity.getInterciclo() < 0 || notasEntity.getInterciclo() > 100) {
            throw new NotaNoValida("El porcentaje ingresado no es valido", notasEntity.getInterciclo());
        } else if (notasEntity.getAprovechamiento2() < 0 || notasEntity.getAprovechamiento2() > 100) {
            throw new NotaNoValida("El porcentaje ingresado no es valido", notasEntity.getAprovechamiento2());
        }
        storage.guarda(notasEntity);
    }

    static private NotasPorPorcentaje toEntity(NotasDTO notas){
        return new NotasPorPorcentaje(notas.nombreEstudainte(), notas.aprovechamiento1(), notas.interciclo(), notas.aprovechamiento2());
    }

    static private Double calculoAprovechamiento(Double nota){
        return (nota*25)/100;
    }

    static private Double calculoIntercilo(Double nota){
        return (nota*20)/100;
    }
}
