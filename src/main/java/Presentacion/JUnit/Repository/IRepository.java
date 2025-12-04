package Presentacion.JUnit.Repository;

public interface IRepository {

    NotasPorPorcentaje guarda(NotasPorPorcentaje notas);
    NotasPorPorcentaje buscarPorID(String nombreEstudainte);

}
