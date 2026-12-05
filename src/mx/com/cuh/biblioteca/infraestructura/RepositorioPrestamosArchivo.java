package mx.com.cuh.biblioteca.infraestructura;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import mx.com.cuh.biblioteca.dominio.Prestamo;
import mx.com.cuh.biblioteca.puertos.RepositorioPrestamos;

/**
 * Implementación concreta 2: persistencia en archivo de texto local.
 */
public class RepositorioPrestamosArchivo implements RepositorioPrestamos {
    private final Path rutaArchivo;

    public RepositorioPrestamosArchivo(String nombreArchivo) {
        this.rutaArchivo = Paths.get(nombreArchivo);
    }

    @Override
    public void guardar(Prestamo prestamo) {
        try {
            String linea = prestamo.aLineaTexto() + System.lineSeparator();
            Files.writeString(
                    rutaArchivo,
                    linea,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new UncheckedIOException("Error al guardar el préstamo en archivo: " + rutaArchivo, e);
        }
    }

    @Override
    public List<Prestamo> obtenerTodos() {
        List<Prestamo> resultado = new ArrayList<>();
        if (!Files.exists(rutaArchivo)) {
            return resultado;
        }
        try {
            List<String> lineas = Files.readAllLines(rutaArchivo, StandardCharsets.UTF_8);
            for (String linea : lineas) {
                if (!linea.isBlank()) {
                    resultado.add(Prestamo.desdeLineaTexto(linea));
                }
            }
            return resultado;
        } catch (IOException e) {
            throw new UncheckedIOException("Error al leer préstamos desde archivo: " + rutaArchivo, e);
        }
    }

    @Override
    public String obtenerTipoAlmacenamiento() {
        return "Archivo Local (" + rutaArchivo.getFileName() + ")";
    }
}
