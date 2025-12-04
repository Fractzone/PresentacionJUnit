package Presentacion.JUnit.Negocio;

// Importaciones de JUnit y Mockito
import Presentacion.JUnit.Ecepciones.NotaNoValida;
import Presentacion.JUnit.Repository.IRepository;
import Presentacion.JUnit.Repository.NotasPorPorcentaje;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

// Indica a JUnit que use la extensión de Mockito
@ExtendWith(MockitoExtension.class)
class ServiceTest {

    // 1. Arrange: Declarar el mock del repositorio (la dependencia)
    // Mockito creará un objeto falso de IRepository
    @Mock
    IRepository mockRepository;

    // 2. Arrange: Inyectar el mock en la clase a probar
    // Mockito creará la instancia de Service y le pasará el mockRepository
    @InjectMocks
    Service service;

    // --- Pruebas de Flujo Normal (Happy Path) ---

    @Test
    void calcularNota_EstudiantePasaLaMateria_RetornaDoce() throws NotaNoValida {
        // Arrange: Configurar el objeto de notas que el mock debe devolver
        NotasPorPorcentaje notasMock = new NotasPorPorcentaje("Test", 90.0, 90.0, 90.0);

        // Arrange: Definir el comportamiento del mock.
        // Cuando alguien llame a buscarPorID("Test") en el mock, debe retornar notasMock
        when(mockRepository.buscarPorID("Test")).thenReturn(notasMock);

        // Act: Ejecutar el método a probar
        Double notaNecesaria = service.calcularNota("Test");

        // Assert: Verificar el resultado
        // Con las notas de 90, la nota necesaria debería ser 12 (el mínimo de la fórmula)
        assertEquals(12.0, notaNecesaria, 0.01, "La nota necesaria debería ser 12.0");
    }

    // --- Pruebas de Excepciones y Casos Límite ---

    @Test
    void guardarNotasEstudainte_NotaNoValidaMayorACien_LanzaExcepcion() {
        // Arrange: Notas con un valor > 100
        NotasDTO notasInvalidas = new NotasDTO("Error", 101.0, 50.0, 50.0);

        // Act & Assert: Verificar que el método lanza la excepción correcta
        // assertThrows verifica que el código dentro del lambda lance la excepción especificada
        assertThrows(NotaNoValida.class, () -> {
            service.guardarNotasEstudainte(notasInvalidas);
        }, "Debería lanzar NotaNoValida si una nota es mayor a 100");
    }
}