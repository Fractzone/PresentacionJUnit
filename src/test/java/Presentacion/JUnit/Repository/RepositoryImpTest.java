package Presentacion.JUnit.Repository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class RepositoryImpTest {

    private RepositoryImp repository;

    // Se ejecuta antes de CADA método de prueba (@Test)
    @BeforeEach
    void setUp() {
        // Inicializar un nuevo repositorio para asegurar que cada prueba es independiente
        repository = new RepositoryImp();
    }

    @Test
    void guarda_GuardaYBuscaEstudianteCorrectamente() {
        // Arrange
        NotasPorPorcentaje notas = new NotasPorPorcentaje("Pedro", 80.0, 70.0, 90.0);

        // Act
        repository.guarda(notas);
        NotasPorPorcentaje resultado = repository.buscarPorID("Pedro");

        // Assert
        assertNotNull(resultado, "El resultado no debe ser nulo después de guardar.");
        assertEquals("Pedro", resultado.getNombreEstudainte(), "El nombre debe coincidir.");
        assertEquals(80.0, resultado.getAprovechamiento1(), "La nota debe coincidir.");
    }

    @Test
    void buscarPorID_EstudianteNoExiste_RetornaNull() {
        // Act
        NotasPorPorcentaje resultado = repository.buscarPorID("EstudianteInexistente");

        // Assert
        assertNull(resultado, "Debe retornar null si el estudiante no fue guardado.");
    }
}