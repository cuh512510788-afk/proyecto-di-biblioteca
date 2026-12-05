package mx.com.cuh.biblioteca.aplicacion;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import mx.com.cuh.biblioteca.dominio.Prestamo;
import mx.com.cuh.biblioteca.puertos.RepositorioPrestamos;

/**
 * Consumidor de la dependencia.
 * Recibe la abstracción por constructor y nunca instancia ni localiza clases concretas.
 */
public class ServicioPrestamoLibros {
    private static final int DIAS_PRESTAMO_ESTANDAR = 7;
    private final RepositorioPrestamos repositorio;

    public ServicioPrestamoLibros(RepositorioPrestamos repositorio) {
        if (repositorio == null) {
            throw new IllegalArgumentException("El repositorio de préstamos no puede ser nulo.");
        }
        this.repositorio = repositorio;
    }

    public Prestamo registrarPrestamo(String isbnLibro, String tituloLibro, String nombreLector) {
        if (isbnLibro == null || isbnLibro.isBlank()) {
            throw new IllegalArgumentException("El ISBN del libro es obligatorio.");
        }
        if (tituloLibro == null || tituloLibro.isBlank()) {
            throw new IllegalArgumentException("El título del libro es obligatorio.");
        }
        if (nombreLector == null || nombreLector.isBlank()) {
            throw new IllegalArgumentException("El nombre del lector es obligatorio.");
        }

        String codigoGenerado = "PREST-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        LocalDate hoy = LocalDate.now();
        LocalDate fechaDevolucion = hoy.plusDays(DIAS_PRESTAMO_ESTANDAR);

        Prestamo nuevoPrestamo = new Prestamo(
                codigoGenerado,
                isbnLibro.trim(),
                tituloLibro.trim(),
                nombreLector.trim(),
                hoy,
                fechaDevolucion);

        repositorio.guardar(nuevoPrestamo);
        System.out.println("-> Préstamo registrado en [" + repositorio.obtenerTipoAlmacenamiento() + "]: " + nuevoPrestamo);
        return nuevoPrestamo;
    }

    public void listarPrestamosRegistrados() {
        List<Prestamo> prestamos = repositorio.obtenerTodos();
        System.out.println("\n=== Préstamos registrados en: " + repositorio.obtenerTipoAlmacenamiento() + " (" + prestamos.size() + ") ===");
        for (Prestamo prestamo : prestamos) {
            System.out.println("   * " + prestamo);
        }
    }
}
