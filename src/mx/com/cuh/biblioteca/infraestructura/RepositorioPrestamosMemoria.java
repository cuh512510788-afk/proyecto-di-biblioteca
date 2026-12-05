package mx.com.cuh.biblioteca.infraestructura;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import mx.com.cuh.biblioteca.dominio.Prestamo;
import mx.com.cuh.biblioteca.puertos.RepositorioPrestamos;

/**
 * Implementación concreta 1: almacenamiento volátil en memoria RAM.
 */
public class RepositorioPrestamosMemoria implements RepositorioPrestamos {
    private final List<Prestamo> almacenMemoria = new ArrayList<>();

    @Override
    public void guardar(Prestamo prestamo) {
        almacenMemoria.add(prestamo);
    }

    @Override
    public List<Prestamo> obtenerTodos() {
        return Collections.unmodifiableList(almacenMemoria);
    }

    @Override
    public String obtenerTipoAlmacenamiento() {
        return "Memoria RAM (ArrayList)";
    }
}
