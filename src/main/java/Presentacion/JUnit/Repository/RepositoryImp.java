package Presentacion.JUnit.Repository;

import java.util.HashMap;

public class RepositoryImp implements IRepository {

    private final HashMap<String, NotasPorPorcentaje> storage = new HashMap<>();

    @Override
    public NotasPorPorcentaje guarda(NotasPorPorcentaje notas){
        storage.put(notas.getNombreEstudainte(), notas);
        return notas;
    }

    @Override
    public NotasPorPorcentaje buscarPorID(String nombreEstudainte){
        return storage.get(nombreEstudainte);
    }
}
