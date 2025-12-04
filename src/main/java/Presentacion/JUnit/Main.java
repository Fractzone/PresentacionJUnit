package Presentacion.JUnit;


import Presentacion.JUnit.Negocio.NotasDTO;
import Presentacion.JUnit.Negocio.Service;
import Presentacion.JUnit.Presentacion.vista;
import Presentacion.JUnit.Repository.IRepository;
import Presentacion.JUnit.Repository.RepositoryImp;

public class Main {
    public static void main(String[] args) {

        IRepository repoNotas = new RepositoryImp();
        Service service = new Service(repoNotas);
        vista Vista = new vista(service);

        NotasDTO notas1 = new NotasDTO("Diego", -76d, 45d, 81d);
        Vista.ingresarNotas(notas1);
        try{
            Vista.mostrarNotaNecesaria("Diego");
        }catch (NullPointerException e){
            System.out.println("No se guardo bien en el repo antes");
        }
    }
}