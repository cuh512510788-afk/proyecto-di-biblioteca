package mx.com.cuh.biblioteca.dominio;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Prestamo {
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private final String codigoPrestamo;
    private final String isbnLibro;
    private final String tituloLibro;
    private final String nombreLector;
    private final LocalDate fechaPrestamo;
    private final LocalDate fechaDevolucionEstimada;

    public Prestamo(
            String codigoPrestamo,
            String isbnLibro,
            String tituloLibro,
            String nombreLector,
            LocalDate fechaPrestamo,
            LocalDate fechaDevolucionEstimada) {
        this.codigoPrestamo = codigoPrestamo;
        this.isbnLibro = isbnLibro;
        this.tituloLibro = tituloLibro;
        this.nombreLector = nombreLector;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucionEstimada = fechaDevolucionEstimada;
    }

    public String getCodigoPrestamo() {
        return codigoPrestamo;
    }

    public String getIsbnLibro() {
        return isbnLibro;
    }

    public String getTituloLibro() {
        return tituloLibro;
    }

    public String getNombreLector() {
        return nombreLector;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucionEstimada() {
        return fechaDevolucionEstimada;
    }

    public String aLineaTexto() {
        return String.join("|",
                codigoPrestamo,
                isbnLibro,
                tituloLibro.replace("|", "/"),
                nombreLector.replace("|", "/"),
                fechaPrestamo.format(FORMATO_FECHA),
                fechaDevolucionEstimada.format(FORMATO_FECHA));
    }

    public static Prestamo desdeLineaTexto(String linea) {
        String[] partes = linea.split("\\|");
        return new Prestamo(
                partes[0],
                partes[1],
                partes[2],
                partes[3],
                LocalDate.parse(partes[4], FORMATO_FECHA),
                LocalDate.parse(partes[5], FORMATO_FECHA));
    }

    @Override
    public String toString() {
        return String.format("[%s] \"%s\" (ISBN: %s) | Lector: %s | Préstamo: %s | Entrega: %s",
                codigoPrestamo,
                tituloLibro,
                isbnLibro,
                nombreLector,
                fechaPrestamo.format(FORMATO_FECHA),
                fechaDevolucionEstimada.format(FORMATO_FECHA));
    }
}
