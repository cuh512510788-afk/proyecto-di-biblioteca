package mx.com.cuh.biblioteca.puertos;

import java.util.List;
import mx.com.cuh.biblioteca.dominio.Prestamo;

/**
 * Abstracción (contrato) de persistencia para el caso de uso de préstamos.
 * El servicio consumidor depende únicamente de esta interfaz.
 */
public interface RepositorioPrestamos {
    void guardar(Prestamo prestamo);

    List<Prestamo> obtenerTodos();

    String obtenerTipoAlmacenamiento();
}
